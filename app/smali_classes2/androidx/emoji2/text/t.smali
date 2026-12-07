.class public final Landroidx/emoji2/text/t;
.super Landroidx/emoji2/text/l;
.source "TypefaceEmojiSpan.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation build Landroidx/annotation/x0;
    value = 0x13
.end annotation


# static fields
.field private static g:Landroid/graphics/Paint;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# instance fields
.field private f:Landroid/text/TextPaint;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/emoji2/text/s;)V
    .locals 0
    .param p1    # Landroidx/emoji2/text/s;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/emoji2/text/l;-><init>(Landroidx/emoji2/text/s;)V

    .line 4
    return-void
.end method

.method private f(Ljava/lang/CharSequence;IILandroid/graphics/Paint;)Landroid/text/TextPaint;
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroid/text/Spanned;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_6

    .line 6
    check-cast p1, Landroid/text/Spanned;

    .line 8
    const-class v0, Landroid/text/style/CharacterStyle;

    .line 10
    invoke-interface {p1, p2, p3, v0}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, [Landroid/text/style/CharacterStyle;

    .line 16
    array-length p2, p1

    .line 17
    if-eqz p2, :cond_4

    .line 19
    array-length p2, p1

    .line 20
    const/4 p3, 0x0

    .line 21
    const/4 v0, 0x1

    .line 22
    if-ne p2, v0, :cond_0

    .line 24
    aget-object p2, p1, p3

    .line 26
    if-ne p2, p0, :cond_0

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object p2, p0, Landroidx/emoji2/text/t;->f:Landroid/text/TextPaint;

    .line 31
    if-nez p2, :cond_1

    .line 33
    new-instance p2, Landroid/text/TextPaint;

    .line 35
    invoke-direct {p2}, Landroid/text/TextPaint;-><init>()V

    .line 38
    iput-object p2, p0, Landroidx/emoji2/text/t;->f:Landroid/text/TextPaint;

    .line 40
    :cond_1
    invoke-virtual {p2, p4}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 43
    :goto_0
    array-length p4, p1

    .line 44
    if-ge p3, p4, :cond_3

    .line 46
    aget-object p4, p1, p3

    .line 48
    instance-of v0, p4, Landroid/text/style/MetricAffectingSpan;

    .line 50
    if-nez v0, :cond_2

    .line 52
    invoke-virtual {p4, p2}, Landroid/text/style/CharacterStyle;->updateDrawState(Landroid/text/TextPaint;)V

    .line 55
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    return-object p2

    .line 59
    :cond_4
    :goto_1
    instance-of p1, p4, Landroid/text/TextPaint;

    .line 61
    if-eqz p1, :cond_5

    .line 63
    check-cast p4, Landroid/text/TextPaint;

    .line 65
    return-object p4

    .line 66
    :cond_5
    return-object v1

    .line 67
    :cond_6
    instance-of p1, p4, Landroid/text/TextPaint;

    .line 69
    if-eqz p1, :cond_7

    .line 71
    check-cast p4, Landroid/text/TextPaint;

    .line 73
    return-object p4

    .line 74
    :cond_7
    return-object v1
.end method

.method private static h()Landroid/graphics/Paint;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/emoji2/text/t;->g:Landroid/graphics/Paint;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroid/text/TextPaint;

    .line 7
    invoke-direct {v0}, Landroid/text/TextPaint;-><init>()V

    .line 10
    sput-object v0, Landroidx/emoji2/text/t;->g:Landroid/graphics/Paint;

    .line 12
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroidx/emoji2/text/g;->g()I

    .line 19
    move-result v1

    .line 20
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 23
    sget-object v0, Landroidx/emoji2/text/t;->g:Landroid/graphics/Paint;

    .line 25
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 27
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    :cond_0
    sget-object v0, Landroidx/emoji2/text/t;->g:Landroid/graphics/Paint;

    .line 32
    return-object v0
.end method


# virtual methods
.method public draw(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V
    .locals 10
    .param p1    # Landroid/graphics/Canvas;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Landroid/annotation/SuppressLint;
            value = {
                "UnknownNullness"
            }
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p4    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .param p9    # Landroid/graphics/Paint;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    move/from16 v0, p6

    .line 3
    move/from16 v1, p8

    .line 5
    move-object/from16 v2, p9

    .line 7
    invoke-direct {p0, p2, p3, p4, v2}, Landroidx/emoji2/text/t;->f(Ljava/lang/CharSequence;IILandroid/graphics/Paint;)Landroid/text/TextPaint;

    .line 10
    move-result-object v5

    .line 11
    if-eqz v5, :cond_0

    .line 13
    iget p2, v5, Landroid/text/TextPaint;->bgColor:I

    .line 15
    if-eqz p2, :cond_0

    .line 17
    invoke-virtual {p0}, Landroidx/emoji2/text/l;->e()I

    .line 20
    move-result p2

    .line 21
    int-to-float p2, p2

    .line 22
    add-float v7, p5, p2

    .line 24
    int-to-float v8, v0

    .line 25
    int-to-float v9, v1

    .line 26
    move-object v3, p0

    .line 27
    move-object v4, p1

    .line 28
    move v6, p5

    .line 29
    invoke-virtual/range {v3 .. v9}, Landroidx/emoji2/text/t;->g(Landroid/graphics/Canvas;Landroid/text/TextPaint;FFFF)V

    .line 32
    :cond_0
    move-object p2, v5

    .line 33
    invoke-static {}, Landroidx/emoji2/text/g;->c()Landroidx/emoji2/text/g;

    .line 36
    move-result-object p3

    .line 37
    invoke-virtual {p3}, Landroidx/emoji2/text/g;->r()Z

    .line 40
    move-result p3

    .line 41
    if-eqz p3, :cond_1

    .line 43
    int-to-float v5, v0

    .line 44
    invoke-virtual {p0}, Landroidx/emoji2/text/l;->e()I

    .line 47
    move-result p3

    .line 48
    int-to-float p3, p3

    .line 49
    add-float v6, p5, p3

    .line 51
    int-to-float v7, v1

    .line 52
    invoke-static {}, Landroidx/emoji2/text/t;->h()Landroid/graphics/Paint;

    .line 55
    move-result-object v8

    .line 56
    move-object v3, p1

    .line 57
    move v4, p5

    .line 58
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 61
    :cond_1
    invoke-virtual {p0}, Landroidx/emoji2/text/l;->d()Landroidx/emoji2/text/s;

    .line 64
    move-result-object p3

    .line 65
    move/from16 p4, p7

    .line 67
    int-to-float p4, p4

    .line 68
    if-eqz p2, :cond_2

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    move-object p2, v2

    .line 72
    :goto_0
    invoke-virtual {p3, p1, p5, p4, p2}, Landroidx/emoji2/text/s;->a(Landroid/graphics/Canvas;FFLandroid/graphics/Paint;)V

    .line 75
    return-void
.end method

.method g(Landroid/graphics/Canvas;Landroid/text/TextPaint;FFFF)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p2}, Landroid/graphics/Paint;->getColor()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Landroid/graphics/Paint;->getStyle()Landroid/graphics/Paint$Style;

    .line 8
    move-result-object v1

    .line 9
    iget v2, p2, Landroid/text/TextPaint;->bgColor:I

    .line 11
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 14
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 16
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 19
    move v3, p6

    .line 20
    move-object p6, p2

    .line 21
    move p2, p3

    .line 22
    move p3, p5

    .line 23
    move p5, v3

    .line 24
    invoke-virtual/range {p1 .. p6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 27
    invoke-virtual {p6, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    invoke-virtual {p6, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 33
    return-void
.end method
