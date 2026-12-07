.class public abstract Landroidx/compose/ui/graphics/shadow/o;
.super Ljava/lang/Object;
.source "ShadowRenderer.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShadowRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShadowRenderer.kt\nandroidx/compose/ui/graphics/shadow/ShadowRenderer\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,138:1\n635#2:139\n141#3:140\n*S KotlinDebug\n*F\n+ 1 ShadowRenderer.kt\nandroidx/compose/ui/graphics/shadow/ShadowRenderer\n*L\n65#1:139\n71#1:140\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u0005JE\u0010\u0017\u001a\u00020\u000b*\u00020\r2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J-\u0010\u001d\u001a\u00020\u000b*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001bH$\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 JQ\u0010!\u001a\u00020\u000b*\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u00082\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0015H$\u00a2\u0006\u0004\u0008!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010#\u001a\u0004\u0008$\u0010%R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010\'R\u0016\u0010*\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010)R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010)R\u0016\u0010+\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010)R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010-R\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100\u00a8\u00062"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/shadow/o;",
        "",
        "Landroidx/compose/ui/graphics/y3;",
        "outline",
        "<init>",
        "(Landroidx/compose/ui/graphics/y3;)V",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/graphics/i2;",
        "e",
        "(J)Landroidx/compose/ui/graphics/i2;",
        "",
        "g",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "colorFilter",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "",
        "alpha",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "b",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/i2;JJLandroidx/compose/ui/graphics/x1;FI)V",
        "Lo0/a;",
        "cornerRadius",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "a",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V",
        "d",
        "()V",
        "f",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V",
        "Landroidx/compose/ui/graphics/y3;",
        "c",
        "()Landroidx/compose/ui/graphics/y3;",
        "Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/graphics/i2;",
        "shadowTint",
        "J",
        "shadowTintColor",
        "generatedSize",
        "Landroidx/compose/ui/unit/x;",
        "Landroidx/compose/ui/unit/x;",
        "generatedLayoutDirection",
        "h",
        "F",
        "generatedDensity",
        "ui-graphics"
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
        "SMAP\nShadowRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShadowRenderer.kt\nandroidx/compose/ui/graphics/shadow/ShadowRenderer\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,138:1\n635#2:139\n141#3:140\n*S KotlinDebug\n*F\n+ 1 ShadowRenderer.kt\nandroidx/compose/ui/graphics/shadow/ShadowRenderer\n*L\n65#1:139\n71#1:140\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/graphics/y3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/graphics/i2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:J

.field private e:J

.field private f:J

.field private g:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:F


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/y3;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/graphics/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/o;->a:Landroidx/compose/ui/graphics/y3;

    .line 6
    sget-object p1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 14
    move-result-wide v0

    .line 15
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->d:J

    .line 17
    sget-object p1, Lo0/a;->b:Lo0/a$a;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Lo0/a;->a()J

    .line 25
    move-result-wide v0

    .line 26
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 28
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Lo0/n;->a()J

    .line 36
    move-result-wide v0

    .line 37
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->f:J

    .line 39
    sget-object p1, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 41
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/o;->g:Landroidx/compose/ui/unit/x;

    .line 43
    const/high16 p1, 0x3f800000    # 1.0f

    .line 45
    iput p1, p0, Landroidx/compose/ui/graphics/shadow/o;->h:F

    .line 47
    return-void
.end method

.method private final e(J)Landroidx/compose/ui/graphics/i2;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/o;->c:Landroidx/compose/ui/graphics/i2;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-wide v1, p0, Landroidx/compose/ui/graphics/shadow/o;->d:J

    .line 7
    invoke-static {v1, v2, p1, p2}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object v0

    .line 15
    :cond_1
    :goto_0
    sget-object v2, Landroidx/compose/ui/graphics/i2;->b:Landroidx/compose/ui/graphics/i2$a;

    .line 17
    const/4 v6, 0x2

    .line 18
    const/4 v7, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    move-wide v3, p1

    .line 21
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/graphics/i2$a;->d(Landroidx/compose/ui/graphics/i2$a;JIILjava/lang/Object;)Landroidx/compose/ui/graphics/i2;

    .line 24
    move-result-object p1

    .line 25
    iput-wide v3, p0, Landroidx/compose/ui/graphics/shadow/o;->d:J

    .line 27
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/o;->c:Landroidx/compose/ui/graphics/i2;

    .line 29
    return-object p1
.end method

.method private final g(Landroidx/compose/ui/graphics/y3;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/graphics/y3$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/y3$a;

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/o;->b:Landroidx/compose/ui/graphics/d4;

    .line 13
    sget-object p1, Lo0/a;->b:Lo0/a$a;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Lo0/a;->a()J

    .line 21
    move-result-wide v0

    .line 22
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 24
    return-void

    .line 25
    :cond_0
    instance-of v0, p1, Landroidx/compose/ui/graphics/y3$c;

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_2

    .line 30
    check-cast p1, Landroidx/compose/ui/graphics/y3$c;

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0}, Lo0/m;->q(Lo0/l;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    iput-object v1, p0, Landroidx/compose/ui/graphics/shadow/o;->b:Landroidx/compose/ui/graphics/d4;

    .line 44
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lo0/l;->t()J

    .line 51
    move-result-wide v0

    .line 52
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 54
    return-void

    .line 55
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->c()Landroidx/compose/ui/graphics/d4;

    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Landroidx/compose/ui/graphics/shadow/o;->b:Landroidx/compose/ui/graphics/d4;

    .line 61
    sget-object p1, Lo0/a;->b:Lo0/a$a;

    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Lo0/a;->a()J

    .line 69
    move-result-wide v0

    .line 70
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 72
    return-void

    .line 73
    :cond_2
    instance-of p1, p1, Landroidx/compose/ui/graphics/y3$b;

    .line 75
    if-eqz p1, :cond_3

    .line 77
    iput-object v1, p0, Landroidx/compose/ui/graphics/shadow/o;->b:Landroidx/compose/ui/graphics/d4;

    .line 79
    sget-object p1, Lo0/a;->b:Lo0/a$a;

    .line 81
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    invoke-static {}, Lo0/a;->a()J

    .line 87
    move-result-wide v0

    .line 88
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 90
    return-void

    .line 91
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 93
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 96
    throw p1
.end method


# virtual methods
.method protected abstract a(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public final b(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/i2;JJLandroidx/compose/ui/graphics/x1;FI)V
    .locals 11
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-wide/from16 v0, p5

    .line 3
    iget-object v2, p0, Landroidx/compose/ui/graphics/shadow/o;->a:Landroidx/compose/ui/graphics/y3;

    .line 5
    invoke-direct {p0, v2}, Landroidx/compose/ui/graphics/shadow/o;->g(Landroidx/compose/ui/graphics/y3;)V

    .line 8
    if-eqz p2, :cond_0

    .line 10
    :goto_0
    move-object v8, p2

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    if-nez p7, :cond_1

    .line 14
    const-wide/16 v2, 0x10

    .line 16
    cmp-long p2, v0, v2

    .line 18
    if-eqz p2, :cond_1

    .line 20
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/graphics/shadow/o;->e(J)Landroidx/compose/ui/graphics/i2;

    .line 23
    move-result-object p2

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p2, 0x0

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->f:J

    .line 29
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 34
    cmp-long p2, v0, v2

    .line 36
    if-nez p2, :cond_2

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-static {v0, v1, p3, p4}, Lo0/n;->k(JJ)Z

    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_3

    .line 45
    iget-object p2, p0, Landroidx/compose/ui/graphics/shadow/o;->g:Landroidx/compose/ui/unit/x;

    .line 47
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 50
    move-result-object v0

    .line 51
    if-ne p2, v0, :cond_3

    .line 53
    iget p2, p0, Landroidx/compose/ui/graphics/shadow/o;->h:F

    .line 55
    invoke-interface {p1}, Landroidx/compose/ui/unit/e;->a()F

    .line 58
    move-result v0

    .line 59
    cmpg-float p2, p2, v0

    .line 61
    if-nez p2, :cond_3

    .line 63
    goto :goto_3

    .line 64
    :cond_3
    :goto_2
    iget-wide v4, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 66
    iget-object v6, p0, Landroidx/compose/ui/graphics/shadow/o;->b:Landroidx/compose/ui/graphics/d4;

    .line 68
    move-object v0, p0

    .line 69
    move-object v1, p1

    .line 70
    move-wide v2, p3

    .line 71
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/ui/graphics/shadow/o;->a(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;)V

    .line 74
    iput-wide p3, p0, Landroidx/compose/ui/graphics/shadow/o;->f:J

    .line 76
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 79
    move-result-object p2

    .line 80
    iput-object p2, p0, Landroidx/compose/ui/graphics/shadow/o;->g:Landroidx/compose/ui/unit/x;

    .line 82
    invoke-interface {p1}, Landroidx/compose/ui/unit/e;->a()F

    .line 85
    move-result p2

    .line 86
    iput p2, p0, Landroidx/compose/ui/graphics/shadow/o;->h:F

    .line 88
    :goto_3
    iget-wide v4, p0, Landroidx/compose/ui/graphics/shadow/o;->e:J

    .line 90
    iget-object v6, p0, Landroidx/compose/ui/graphics/shadow/o;->b:Landroidx/compose/ui/graphics/d4;

    .line 92
    move-object v0, p0

    .line 93
    move-object v1, p1

    .line 94
    move-wide v2, p3

    .line 95
    move-object/from16 v9, p7

    .line 97
    move/from16 v7, p8

    .line 99
    move/from16 v10, p9

    .line 101
    invoke-virtual/range {v0 .. v10}, Landroidx/compose/ui/graphics/shadow/o;->f(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V

    .line 104
    return-void
.end method

.method public final c()Landroidx/compose/ui/graphics/y3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/graphics/shadow/o;->a:Landroidx/compose/ui/graphics/y3;

    .line 3
    return-object v0
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lo0/n;->b:Lo0/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/n;->a()J

    .line 9
    move-result-wide v0

    .line 10
    iput-wide v0, p0, Landroidx/compose/ui/graphics/shadow/o;->f:J

    .line 12
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 14
    iput-object v0, p0, Landroidx/compose/ui/graphics/shadow/o;->g:Landroidx/compose/ui/unit/x;

    .line 16
    const/high16 v0, 0x3f800000    # 1.0f

    .line 18
    iput v0, p0, Landroidx/compose/ui/graphics/shadow/o;->h:F

    .line 20
    return-void
.end method

.method protected abstract f(Landroidx/compose/ui/graphics/drawscope/f;JJLandroidx/compose/ui/graphics/d4;FLandroidx/compose/ui/graphics/i2;Landroidx/compose/ui/graphics/x1;I)V
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method
