.class public final Landroidx/compose/ui/graphics/k0;
.super Ljava/lang/Object;
.source "AndroidColorFilter.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a#\u0010\u000b\u001a\u00060\u0001j\u0002`\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001b\u0010\u000f\u001a\u00060\u0001j\u0002`\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a#\u0010\u0013\u001a\u00060\u0001j\u0002`\n2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\r2\n\u0010\u0015\u001a\u00060\u0001j\u0002`\nH\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001a*\u000c\u0008\u0000\u0010\u001c\"\u00020\u00012\u00020\u0001\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/i2;",
        "Landroid/graphics/ColorFilter;",
        "e",
        "(Landroidx/compose/ui/graphics/i2;)Landroid/graphics/ColorFilter;",
        "f",
        "(Landroid/graphics/ColorFilter;)Landroidx/compose/ui/graphics/i2;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "Landroidx/compose/ui/graphics/NativeColorFilter;",
        "d",
        "(JI)Landroid/graphics/ColorFilter;",
        "Landroidx/compose/ui/graphics/k2;",
        "colorMatrix",
        "a",
        "([F)Landroid/graphics/ColorFilter;",
        "multiply",
        "add",
        "c",
        "(JJ)Landroid/graphics/ColorFilter;",
        "filter",
        "b",
        "(Landroid/graphics/ColorFilter;)[F",
        "",
        "g",
        "()Z",
        "h",
        "NativeColorFilter",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a([F)Landroid/graphics/ColorFilter;
    .locals 1
    .param p0    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/ColorMatrixColorFilter;

    .line 3
    invoke-direct {v0, p0}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 6
    return-object v0
.end method

.method public static final b(Landroid/graphics/ColorFilter;)[F
    .locals 1
    .param p0    # Landroid/graphics/ColorFilter;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/compose/ui/graphics/m2;->a:Landroidx/compose/ui/graphics/m2;

    .line 7
    check-cast p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 9
    invoke-virtual {v0, p0}, Landroidx/compose/ui/graphics/m2;->a(Landroid/graphics/ColorMatrixColorFilter;)[F

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 16
    const-string v0, "Unable to obtain ColorMatrix from Android ColorMatrixColorFilter. This method was invoked on an unsupported Android version"

    .line 18
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static final c(JJ)Landroid/graphics/ColorFilter;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/LightingColorFilter;

    .line 3
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 6
    move-result p0

    .line 7
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 10
    move-result p1

    .line 11
    invoke-direct {v0, p0, p1}, Landroid/graphics/LightingColorFilter;-><init>(II)V

    .line 14
    return-object v0
.end method

.method public static final d(JI)Landroid/graphics/ColorFilter;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1d

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/ui/graphics/t1;->a:Landroidx/compose/ui/graphics/t1;

    .line 9
    invoke-virtual {v0, p0, p1, p2}, Landroidx/compose/ui/graphics/t1;->a(JI)Landroid/graphics/BlendModeColorFilter;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 16
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/j2;->t(J)I

    .line 19
    move-result p0

    .line 20
    invoke-static {p2}, Landroidx/compose/ui/graphics/f0;->d(I)Landroid/graphics/PorterDuff$Mode;

    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v0, p0, p1}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 27
    return-object v0
.end method

.method public static final e(Landroidx/compose/ui/graphics/i2;)Landroid/graphics/ColorFilter;
    .locals 0
    .param p0    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/i2;->a()Landroid/graphics/ColorFilter;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(Landroid/graphics/ColorFilter;)Landroidx/compose/ui/graphics/i2;
    .locals 8
    .param p0    # Landroid/graphics/ColorFilter;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x1d

    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    if-gt v0, v1, :cond_0

    .line 7
    invoke-static {p0}, Landroidx/compose/ui/graphics/i0;->a(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    sget-object v0, Landroidx/compose/ui/graphics/t1;->a:Landroidx/compose/ui/graphics/t1;

    .line 15
    invoke-static {p0}, Landroidx/compose/ui/graphics/j0;->a(Ljava/lang/Object;)Landroid/graphics/BlendModeColorFilter;

    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {v0, p0}, Landroidx/compose/ui/graphics/t1;->b(Landroid/graphics/BlendModeColorFilter;)Landroidx/compose/ui/graphics/o1;

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    instance-of v0, p0, Landroid/graphics/LightingColorFilter;

    .line 26
    if-eqz v0, :cond_1

    .line 28
    new-instance v1, Landroidx/compose/ui/graphics/t3;

    .line 30
    move-object v0, p0

    .line 31
    check-cast v0, Landroid/graphics/LightingColorFilter;

    .line 33
    invoke-virtual {v0}, Landroid/graphics/LightingColorFilter;->getColorMultiply()I

    .line 36
    move-result v2

    .line 37
    invoke-static {v2}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 40
    move-result-wide v2

    .line 41
    invoke-virtual {v0}, Landroid/graphics/LightingColorFilter;->getColorAdd()I

    .line 44
    move-result v0

    .line 45
    invoke-static {v0}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 48
    move-result-wide v4

    .line 49
    const/4 v7, 0x0

    .line 50
    move-object v6, p0

    .line 51
    invoke-direct/range {v1 .. v7}, Landroidx/compose/ui/graphics/t3;-><init>(JJLandroid/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    return-object v1

    .line 55
    :cond_1
    move-object v6, p0

    .line 56
    nop

    .line 57
    instance-of p0, v6, Landroid/graphics/ColorMatrixColorFilter;

    .line 59
    if-eqz p0, :cond_2

    .line 61
    new-instance p0, Landroidx/compose/ui/graphics/l2;

    .line 63
    const/4 v0, 0x0

    .line 64
    invoke-direct {p0, v0, v6, v0}, Landroidx/compose/ui/graphics/l2;-><init>([FLandroid/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 67
    return-object p0

    .line 68
    :cond_2
    new-instance p0, Landroidx/compose/ui/graphics/i2;

    .line 70
    invoke-direct {p0, v6}, Landroidx/compose/ui/graphics/i2;-><init>(Landroid/graphics/ColorFilter;)V

    .line 73
    return-object p0
.end method

.method public static final g()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public static final h()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method
