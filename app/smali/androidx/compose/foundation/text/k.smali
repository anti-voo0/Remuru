.class final Landroidx/compose/foundation/text/k;
.super Ljava/lang/Object;
.source "TextAutoSize.kt"

# interfaces
.implements Landroidx/compose/foundation/text/m6;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextAutoSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAutoSize.kt\nandroidx/compose/foundation/text/AutoSizeStepBased\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n1#1,256:1\n187#2,2:257\n187#2,2:259\n*S KotlinDebug\n*F\n+ 1 TextAutoSize.kt\nandroidx/compose/foundation/text/AutoSizeStepBased\n*L\n139#1:257,2\n144#1:259,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0013\u0010\u000c\u001a\u00020\t*\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0013\u0010\r\u001a\u00020\t*\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000bJ#\u0010\u0013\u001a\u00020\u0002*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\t2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/foundation/text/k;",
        "Landroidx/compose/foundation/text/m6;",
        "Landroidx/compose/ui/unit/a0;",
        "minFontSize",
        "maxFontSize",
        "stepSize",
        "<init>",
        "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/text/m4;",
        "",
        "b",
        "(Landroidx/compose/ui/text/m4;)Z",
        "c",
        "d",
        "Landroidx/compose/foundation/text/modifiers/d0;",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/text/f;",
        "text",
        "a",
        "(Landroidx/compose/foundation/text/modifiers/d0;JLandroidx/compose/ui/text/f;)J",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "J",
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
        "SMAP\nTextAutoSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAutoSize.kt\nandroidx/compose/foundation/text/AutoSizeStepBased\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnit\n*L\n1#1,256:1\n187#2,2:257\n187#2,2:259\n*S KotlinDebug\n*F\n+ 1 TextAutoSize.kt\nandroidx/compose/foundation/text/AutoSizeStepBased\n*L\n139#1:257,2\n144#1:259,2\n*E\n"
    }
.end annotation


# instance fields
.field private b:J

.field private final c:J

.field private final d:J


# direct methods
.method private constructor <init>(JJJ)V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/foundation/text/k;->b:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/foundation/text/k;->c:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/foundation/text/k;->d:J

    .line 6
    sget-object v0, Landroidx/compose/ui/unit/a0;->b:Landroidx/compose/ui/unit/a0$a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    move-result-wide v1

    .line 8
    invoke-static {p1, p2, v1, v2}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    move-result p1

    if-nez p1, :cond_7

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    move-result-wide p1

    .line 11
    invoke-static {p3, p4, p1, p2}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    move-result p1

    if-nez p1, :cond_6

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Landroidx/compose/ui/unit/a0;->b()J

    move-result-wide p1

    .line 14
    invoke-static {p5, p6, p1, p2}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    move-result p1

    if-nez p1, :cond_5

    .line 15
    iget-wide p1, p0, Landroidx/compose/foundation/text/k;->b:J

    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->m(J)J

    move-result-wide p1

    invoke-static {p3, p4}, Landroidx/compose/ui/unit/a0;->m(J)J

    move-result-wide v0

    invoke-static {p1, p2, v0, v1}, Landroidx/compose/ui/unit/c0;->g(JJ)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-wide p1, p0, Landroidx/compose/foundation/text/k;->b:J

    .line 16
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/unit/b0;->c(JJ)V

    .line 17
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    move-result p1

    invoke-static {p3, p4}, Landroidx/compose/ui/unit/a0;->n(J)F

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    if-lez p1, :cond_0

    .line 18
    iput-wide p3, p0, Landroidx/compose/foundation/text/k;->b:J

    .line 19
    :cond_0
    invoke-static {p5, p6}, Landroidx/compose/ui/unit/a0;->m(J)J

    move-result-wide p1

    sget-object v0, Landroidx/compose/ui/unit/c0;->b:Landroidx/compose/ui/unit/c0$a;

    .line 20
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/internal/d;->a(Landroidx/compose/ui/unit/c0$a;J)Z

    move-result p1

    if-eqz p1, :cond_2

    const-wide p1, 0x100000000L

    const v0, 0x38d1b717    # 1.0E-4f

    .line 21
    invoke-static {p1, p2, v0}, Landroidx/compose/ui/unit/b0;->v(JF)J

    move-result-wide p1

    .line 22
    invoke-static {p5, p6, p1, p2}, Landroidx/compose/ui/unit/b0;->c(JJ)V

    .line 23
    invoke-static {p5, p6}, Landroidx/compose/ui/unit/a0;->n(J)F

    move-result p5

    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    move-result p1

    invoke-static {p5, p1}, Ljava/lang/Float;->compare(FF)I

    move-result p1

    if-ltz p1, :cond_1

    goto :goto_0

    .line 24
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 25
    const-string p2, "AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp"

    .line 26
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 27
    :cond_2
    :goto_0
    iget-wide p1, p0, Landroidx/compose/foundation/text/k;->b:J

    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    move-result p1

    const/4 p2, 0x0

    cmpg-float p1, p1, p2

    if-ltz p1, :cond_4

    .line 28
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/a0;->n(J)F

    move-result p1

    cmpg-float p1, p1, p2

    if-ltz p1, :cond_3

    return-void

    .line 29
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "AutoSize.StepBased: maxFontSize must not be negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 30
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "AutoSize.StepBased: minFontSize must not be negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 31
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 32
    const-string p2, "AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp"

    .line 33
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 34
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 35
    const-string p2, "AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp"

    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 37
    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    const-string p2, "AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp"

    .line 39
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public synthetic constructor <init>(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/foundation/text/k;-><init>(JJJ)V

    return-void
.end method

.method private final b(Landroidx/compose/ui/text/m4;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->h()I

    .line 8
    move-result v0

    .line 9
    sget-object v1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 17
    move-result v2

    .line 18
    if-ne v0, v2, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/text/style/z;->e()I

    .line 27
    move-result v2

    .line 28
    if-ne v0, v2, :cond_1

    .line 30
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/k;->c(Landroidx/compose/ui/text/m4;)Z

    .line 33
    move-result p1

    .line 34
    return p1

    .line 35
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/text/style/z;->d()I

    .line 41
    move-result v2

    .line 42
    if-ne v0, v2, :cond_2

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/text/style/z;->c()I

    .line 51
    move-result v2

    .line 52
    if-ne v0, v2, :cond_3

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 61
    move-result v1

    .line 62
    if-ne v0, v1, :cond_4

    .line 64
    :goto_1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/k;->d(Landroidx/compose/ui/text/m4;)Z

    .line 67
    move-result p1

    .line 68
    return p1

    .line 69
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 71
    new-instance v1, Ljava/lang/StringBuilder;

    .line 73
    const-string v2, "TextOverflow type "

    .line 75
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->h()I

    .line 85
    move-result p1

    .line 86
    invoke-static {p1}, Landroidx/compose/ui/text/style/z;->k(I)Ljava/lang/String;

    .line 89
    move-result-object p1

    .line 90
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    const-string p1, " is not supported."

    .line 95
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    move-result-object p1

    .line 102
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 105
    throw v0
.end method

.method private final c(Landroidx/compose/ui/text/m4;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->g()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->f()Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 17
    return p1
.end method

.method private final d(Landroidx/compose/ui/text/m4;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->o()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_4

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_3

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->h()I

    .line 18
    move-result v0

    .line 19
    sget-object v3, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/ui/text/style/z;->d()I

    .line 27
    move-result v4

    .line 28
    if-ne v0, v4, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {}, Landroidx/compose/ui/text/style/z;->c()I

    .line 37
    move-result v4

    .line 38
    if-ne v0, v4, :cond_1

    .line 40
    :goto_0
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/k;->c(Landroidx/compose/ui/text/m4;)Z

    .line 43
    move-result p1

    .line 44
    return p1

    .line 45
    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 51
    move-result v3

    .line 52
    if-ne v0, v3, :cond_2

    .line 54
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->o()I

    .line 57
    move-result v0

    .line 58
    sub-int/2addr v0, v2

    .line 59
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/m4;->E(I)Z

    .line 62
    move-result p1

    .line 63
    return p1

    .line 64
    :cond_2
    return v1

    .line 65
    :cond_3
    invoke-virtual {p1, v1}, Landroidx/compose/ui/text/m4;->E(I)Z

    .line 68
    move-result p1

    .line 69
    return p1

    .line 70
    :cond_4
    return v1
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/text/modifiers/d0;JLandroidx/compose/ui/text/f;)J
    .locals 13
    .param p1    # Landroidx/compose/foundation/text/modifiers/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-wide v1, p0, Landroidx/compose/foundation/text/k;->d:J

    .line 3
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 6
    move-result v6

    .line 7
    iget-wide v1, p0, Landroidx/compose/foundation/text/k;->b:J

    .line 9
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 12
    move-result v7

    .line 13
    iget-wide v1, p0, Landroidx/compose/foundation/text/k;->c:J

    .line 15
    invoke-interface {p1, v1, v2}, Landroidx/compose/ui/unit/e;->s8(J)F

    .line 18
    move-result v8

    .line 19
    add-float v1, v7, v8

    .line 21
    const/4 v2, 0x2

    .line 22
    int-to-float v9, v2

    .line 23
    div-float/2addr v1, v9

    .line 24
    move v10, v1

    .line 25
    move v12, v7

    .line 26
    move v11, v8

    .line 27
    :goto_0
    sub-float v1, v11, v12

    .line 29
    cmpl-float v1, v1, v6

    .line 31
    if-ltz v1, :cond_1

    .line 33
    invoke-interface {p1, v10}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 36
    move-result-wide v4

    .line 37
    move-object v0, p1

    .line 38
    move-wide v1, p2

    .line 39
    move-object/from16 v3, p4

    .line 41
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/text/modifiers/d0;->R7(JLandroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/m4;

    .line 44
    move-result-object v4

    .line 45
    invoke-direct {p0, v4}, Landroidx/compose/foundation/text/k;->b(Landroidx/compose/ui/text/m4;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_0

    .line 51
    move v11, v10

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    move v12, v10

    .line 54
    :goto_1
    add-float v1, v12, v11

    .line 56
    div-float v10, v1, v9

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    sub-float/2addr v12, v7

    .line 60
    div-float/2addr v12, v6

    .line 61
    float-to-double v1, v12

    .line 62
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 65
    move-result-wide v1

    .line 66
    double-to-float v1, v1

    .line 67
    mul-float/2addr v1, v6

    .line 68
    add-float/2addr v7, v1

    .line 69
    add-float/2addr v6, v7

    .line 70
    cmpg-float v1, v6, v8

    .line 72
    if-gtz v1, :cond_2

    .line 74
    invoke-interface {p1, v6}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 77
    move-result-wide v4

    .line 78
    move-object v0, p1

    .line 79
    move-wide v1, p2

    .line 80
    move-object/from16 v3, p4

    .line 82
    invoke-interface/range {v0 .. v5}, Landroidx/compose/foundation/text/modifiers/d0;->R7(JLandroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/m4;

    .line 85
    move-result-object v1

    .line 86
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/k;->b(Landroidx/compose/ui/text/m4;)Z

    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_2

    .line 92
    move v7, v6

    .line 93
    :cond_2
    invoke-interface {p1, v7}, Landroidx/compose/ui/unit/e;->I1(F)J

    .line 96
    move-result-wide v0

    .line 97
    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 8
    return v1

    .line 9
    :cond_1
    instance-of v2, p1, Landroidx/compose/foundation/text/k;

    .line 11
    if-nez v2, :cond_2

    .line 13
    return v1

    .line 14
    :cond_2
    check-cast p1, Landroidx/compose/foundation/text/k;

    .line 16
    iget-wide v2, p1, Landroidx/compose/foundation/text/k;->b:J

    .line 18
    iget-wide v4, p0, Landroidx/compose/foundation/text/k;->b:J

    .line 20
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_3

    .line 26
    return v1

    .line 27
    :cond_3
    iget-wide v2, p1, Landroidx/compose/foundation/text/k;->c:J

    .line 29
    iget-wide v4, p0, Landroidx/compose/foundation/text/k;->c:J

    .line 31
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_4

    .line 37
    return v1

    .line 38
    :cond_4
    iget-wide v2, p1, Landroidx/compose/foundation/text/k;->d:J

    .line 40
    iget-wide v4, p0, Landroidx/compose/foundation/text/k;->d:J

    .line 42
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/unit/a0;->j(JJ)Z

    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_5

    .line 48
    return v1

    .line 49
    :cond_5
    return v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/k;->b:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/a0;->o(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/foundation/text/k;->c:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/h4;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v1, p0, Landroidx/compose/foundation/text/k;->d:J

    .line 18
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 21
    move-result v1

    .line 22
    add-int/2addr v1, v0

    .line 23
    return v1
.end method
