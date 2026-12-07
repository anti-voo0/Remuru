.class public final Lc0/f0;
.super Ljava/lang/Object;
.source "ExpressiveMotionTokens.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u001c\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0006\u001a\u0004\u0008\n\u0010\u0008R\u001a\u0010\r\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0006\u001a\u0004\u0008\u000c\u0010\u0008R\u001a\u0010\u000f\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0008R\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0006\u001a\u0004\u0008\u0011\u0010\u0008R\u001a\u0010\u0014\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0006\u001a\u0004\u0008\u0013\u0010\u0008R\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0006\u001a\u0004\u0008\u000e\u0010\u0008R\u001a\u0010\u0017\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0006\u001a\u0004\u0008\u0010\u0010\u0008R\u001a\u0010\u001a\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0006\u001a\u0004\u0008\u0019\u0010\u0008R\u001a\u0010\u001c\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0006\u001a\u0004\u0008\u001b\u0010\u0008R\u001a\u0010\u001d\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0006\u001a\u0004\u0008\u0016\u0010\u0008R\u001a\u0010\u001f\u001a\u00020\u00048\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u0006\u001a\u0004\u0008\u0018\u0010\u0008\u00a8\u0006 "
    }
    d2 = {
        "Lc0/f0;",
        "",
        "<init>",
        "()V",
        "",
        "b",
        "F",
        "c",
        "()F",
        "SpringDefaultSpatialDamping",
        "d",
        "SpringDefaultSpatialStiffness",
        "a",
        "SpringDefaultEffectsDamping",
        "e",
        "SpringDefaultEffectsStiffness",
        "f",
        "g",
        "SpringFastSpatialDamping",
        "h",
        "SpringFastSpatialStiffness",
        "SpringFastEffectsDamping",
        "i",
        "SpringFastEffectsStiffness",
        "j",
        "k",
        "SpringSlowSpatialDamping",
        "l",
        "SpringSlowSpatialStiffness",
        "SpringSlowEffectsDamping",
        "m",
        "SpringSlowEffectsStiffness",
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


# static fields
.field public static final a:Lc0/f0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F = 0.8f

.field private static final c:F = 380.0f

.field private static final d:F = 1.0f

.field private static final e:F = 1600.0f

.field private static final f:F = 0.6f

.field private static final g:F = 800.0f

.field private static final h:F = 1.0f

.field private static final i:F = 3800.0f

.field private static final j:F = 0.8f

.field private static final k:F = 200.0f

.field private static final l:F = 1.0f

.field private static final m:F = 800.0f

.field public static final n:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lc0/f0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lc0/f0;->a:Lc0/f0;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->d:F

    .line 3
    return v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->e:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->b:F

    .line 3
    return v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->c:F

    .line 3
    return v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->h:F

    .line 3
    return v0
.end method

.method public final f()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->i:F

    .line 3
    return v0
.end method

.method public final g()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->f:F

    .line 3
    return v0
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->g:F

    .line 3
    return v0
.end method

.method public final i()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->l:F

    .line 3
    return v0
.end method

.method public final j()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->m:F

    .line 3
    return v0
.end method

.method public final k()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->j:F

    .line 3
    return v0
.end method

.method public final l()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/f0;->k:F

    .line 3
    return v0
.end method
