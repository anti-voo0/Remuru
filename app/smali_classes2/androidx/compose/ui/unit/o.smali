.class public interface abstract Landroidx/compose/ui/unit/o;
.super Ljava/lang/Object;
.source "FontScaling.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/unit/o$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFontScaling.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,64:1\n53#2,4:65\n*S KotlinDebug\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n*L\n55#1:65,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u0008g\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0017\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\u00088&X\u00a7\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\t\u0010\n\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u000e\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/unit/o;",
        "",
        "Landroidx/compose/ui/unit/i;",
        "Landroidx/compose/ui/unit/a0;",
        "i0",
        "(F)J",
        "H",
        "(J)F",
        "",
        "s0",
        "()F",
        "getFontScale$annotations",
        "()V",
        "fontScale",
        "ui-unit"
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
        "SMAP\nFontScaling.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,64:1\n53#2,4:65\n*S KotlinDebug\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n*L\n55#1:65,4\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic B9(Landroidx/compose/ui/unit/o;J)F
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/compose/ui/unit/o;->H(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic l6(Landroidx/compose/ui/unit/o;F)J
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/unit/o;->i0(F)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method


# virtual methods
.method public H(J)F
    .locals 3
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->m(J)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Landroidx/compose/ui/unit/c0;->b:Landroidx/compose/ui/unit/c0$a;

    .line 7
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/internal/d;->a(Landroidx/compose/ui/unit/c0$a;J)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    const-string v0, "Only Sp can convert to Px"

    .line 15
    invoke-static {v0}, Landroidx/compose/ui/unit/q;->d(Ljava/lang/String;)V

    .line 18
    :cond_0
    sget-object v0, Lg1/b;->a:Lg1/b;

    .line 20
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Lg1/b;->h(F)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 30
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 33
    move-result p1

    .line 34
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 37
    move-result p2

    .line 38
    :goto_0
    mul-float/2addr p2, p1

    .line 39
    return p2

    .line 40
    :cond_1
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 43
    move-result v1

    .line 44
    invoke-virtual {v0, v1}, Lg1/b;->b(F)Lg1/a;

    .line 47
    move-result-object v0

    .line 48
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/a0;->n(J)F

    .line 51
    move-result p1

    .line 52
    if-nez v0, :cond_2

    .line 54
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 57
    move-result p2

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-interface {v0, p1}, Lg1/a;->b(F)F

    .line 62
    move-result p1

    .line 63
    return p1
.end method

.method public i0(F)J
    .locals 4
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lg1/b;->a:Lg1/b;

    .line 3
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0, v1}, Lg1/b;->h(F)Z

    .line 10
    move-result v1

    .line 11
    const-wide v2, 0x100000000L

    .line 16
    if-nez v1, :cond_0

    .line 18
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 21
    move-result v0

    .line 22
    div-float/2addr p1, v0

    .line 23
    invoke-static {v2, v3, p1}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 26
    move-result-wide v0

    .line 27
    return-wide v0

    .line 28
    :cond_0
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 31
    move-result v1

    .line 32
    invoke-virtual {v0, v1}, Lg1/b;->b(F)Lg1/a;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    invoke-interface {v0, p1}, Lg1/a;->a(F)F

    .line 41
    move-result p1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-interface {p0}, Landroidx/compose/ui/unit/o;->s0()F

    .line 46
    move-result v0

    .line 47
    div-float/2addr p1, v0

    .line 48
    :goto_0
    invoke-static {v2, v3, p1}, Landroidx/compose/ui/unit/b0;->v(JF)J

    .line 51
    move-result-wide v0

    .line 52
    return-wide v0
.end method

.method public abstract s0()F
.end method
