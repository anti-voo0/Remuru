.class public final Landroidx/compose/ui/input/pointer/t;
.super Ljava/lang/Object;
.source "PointerEvent.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPointerEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,1252:1\n1251#1:1263\n65#2:1253\n69#2:1256\n65#2:1264\n69#2:1267\n60#3:1254\n70#3:1257\n85#3:1260\n90#3:1262\n60#3:1265\n70#3:1268\n60#3:1271\n85#3:1274\n70#3:1276\n90#3:1279\n23#4:1255\n23#4:1258\n23#4:1266\n23#4:1269\n23#4:1272\n23#4:1277\n54#5:1259\n59#5:1261\n54#5:1273\n59#5:1278\n57#6:1270\n61#6:1275\n*S KotlinDebug\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n*L\n1233#1:1263\n1215#1:1253\n1216#1:1256\n1236#1:1264\n1237#1:1267\n1215#1:1254\n1216#1:1257\n1217#1:1260\n1218#1:1262\n1236#1:1265\n1237#1:1268\n1240#1:1271\n1241#1:1274\n1244#1:1276\n1245#1:1279\n1215#1:1255\n1216#1:1258\n1236#1:1266\n1237#1:1269\n1240#1:1272\n1244#1:1277\n1217#1:1259\n1218#1:1261\n1241#1:1273\n1245#1:1278\n1240#1:1270\n1244#1:1275\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0003\u001a\u0011\u0010\u0008\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0011\u0010\u000c\u001a\u00020\t*\u00020\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\t*\u00020\u00002\u0008\u0008\u0002\u0010\r\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0003\u001a\u0013\u0010\u0011\u001a\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0003\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0014\u001a\u001b\u0010\u0019\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a!\u0010\u001d\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u0014\u0010 \u001a\u00020\u001f*\u00020\u0001H\u0082\u0008\u00a2\u0006\u0004\u0008 \u0010!\u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/f0;",
        "",
        "b",
        "(Landroidx/compose/ui/input/pointer/f0;)Z",
        "c",
        "d",
        "e",
        "p",
        "q",
        "Lo0/g;",
        "k",
        "(Landroidx/compose/ui/input/pointer/f0;)J",
        "m",
        "ignoreConsumed",
        "n",
        "(Landroidx/compose/ui/input/pointer/f0;Z)J",
        "l",
        "a",
        "",
        "g",
        "(Landroidx/compose/ui/input/pointer/f0;)V",
        "h",
        "f",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "i",
        "(Landroidx/compose/ui/input/pointer/f0;J)Z",
        "Lo0/n;",
        "extendedTouchPadding",
        "j",
        "(Landroidx/compose/ui/input/pointer/f0;JJ)Z",
        "",
        "r",
        "(Z)I",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPointerEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,1252:1\n1251#1:1263\n65#2:1253\n69#2:1256\n65#2:1264\n69#2:1267\n60#3:1254\n70#3:1257\n85#3:1260\n90#3:1262\n60#3:1265\n70#3:1268\n60#3:1271\n85#3:1274\n70#3:1276\n90#3:1279\n23#4:1255\n23#4:1258\n23#4:1266\n23#4:1269\n23#4:1272\n23#4:1277\n54#5:1259\n59#5:1261\n54#5:1273\n59#5:1278\n57#6:1270\n61#6:1275\n*S KotlinDebug\n*F\n+ 1 PointerEvent.kt\nandroidx/compose/ui/input/pointer/PointerEventKt\n*L\n1233#1:1263\n1215#1:1253\n1216#1:1256\n1236#1:1264\n1237#1:1267\n1215#1:1254\n1216#1:1257\n1217#1:1260\n1218#1:1262\n1236#1:1265\n1237#1:1268\n1240#1:1271\n1241#1:1274\n1244#1:1276\n1245#1:1279\n1215#1:1255\n1216#1:1258\n1236#1:1266\n1237#1:1269\n1240#1:1272\n1244#1:1277\n1217#1:1259\n1218#1:1261\n1241#1:1273\n1245#1:1278\n1240#1:1270\n1244#1:1275\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption has been deprecated. Use isConsumed instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "isConsumed"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final b(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static final c(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final d(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static final e(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 1
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public static final f(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 0
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Use consume() instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "consume()"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 4
    return-void
.end method

.method public static final g(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 2
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption has been deprecated. Use consume() instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "if (pressed != previousPressed) consume()"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->C()Z

    .line 8
    move-result v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 14
    :cond_0
    return-void
.end method

.method public static final h(Landroidx/compose/ui/input/pointer/f0;)V
    .locals 4
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption has been deprecated. Use consume() instead."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "if (positionChange() != Offset.Zero) consume()"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/input/pointer/t;->n(Landroidx/compose/ui/input/pointer/f0;Z)J

    .line 5
    move-result-wide v0

    .line 6
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->c()J

    .line 14
    move-result-wide v2

    .line 15
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 24
    :cond_0
    return-void
.end method

.method public static final i(Landroidx/compose/ui/input/pointer/f0;J)Z
    .locals 7
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Use isOutOfBounds() that supports minimum touch target"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "this.isOutOfBounds(size, extendedTouchPadding)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 p0, 0x20

    .line 7
    shr-long v2, v0, p0

    .line 9
    long-to-int v2, v2

    .line 10
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 13
    move-result v2

    .line 14
    const-wide v3, 0xffffffffL

    .line 19
    and-long/2addr v0, v3

    .line 20
    long-to-int v0, v0

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    move-result v0

    .line 25
    shr-long v5, p1, p0

    .line 27
    long-to-int p0, v5

    .line 28
    and-long/2addr p1, v3

    .line 29
    long-to-int p1, p1

    .line 30
    const/4 p2, 0x0

    .line 31
    cmpg-float v1, v2, p2

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x1

    .line 35
    if-gez v1, :cond_0

    .line 37
    move v1, v4

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v1, v3

    .line 40
    :goto_0
    int-to-float p0, p0

    .line 41
    cmpl-float p0, v2, p0

    .line 43
    if-lez p0, :cond_1

    .line 45
    move p0, v4

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move p0, v3

    .line 48
    :goto_1
    or-int/2addr p0, v1

    .line 49
    cmpg-float p2, v0, p2

    .line 51
    if-gez p2, :cond_2

    .line 53
    move p2, v4

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move p2, v3

    .line 56
    :goto_2
    or-int/2addr p0, p2

    .line 57
    int-to-float p1, p1

    .line 58
    cmpl-float p1, v0, p1

    .line 60
    if-lez p1, :cond_3

    .line 62
    move v3, v4

    .line 63
    :cond_3
    or-int/2addr p0, v3

    .line 64
    return p0
.end method

.method public static final j(Landroidx/compose/ui/input/pointer/f0;JJ)Z
    .locals 10
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->d()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x1

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    move v0, v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v0, v2

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 24
    move-result-wide v4

    .line 25
    const/16 p0, 0x20

    .line 27
    shr-long v6, v4, p0

    .line 29
    long-to-int v1, v6

    .line 30
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    move-result v1

    .line 34
    const-wide v6, 0xffffffffL

    .line 39
    and-long/2addr v4, v6

    .line 40
    long-to-int v4, v4

    .line 41
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    move-result v4

    .line 45
    shr-long v8, p3, p0

    .line 47
    long-to-int v5, v8

    .line 48
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    move-result v5

    .line 52
    int-to-float v0, v0

    .line 53
    mul-float/2addr v5, v0

    .line 54
    shr-long v8, p1, p0

    .line 56
    long-to-int p0, v8

    .line 57
    int-to-float p0, p0

    .line 58
    add-float/2addr p0, v5

    .line 59
    and-long/2addr p3, v6

    .line 60
    long-to-int p3, p3

    .line 61
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 64
    move-result p3

    .line 65
    mul-float/2addr p3, v0

    .line 66
    and-long/2addr p1, v6

    .line 67
    long-to-int p1, p1

    .line 68
    int-to-float p1, p1

    .line 69
    add-float/2addr p1, p3

    .line 70
    neg-float p2, v5

    .line 71
    cmpg-float p2, v1, p2

    .line 73
    if-gez p2, :cond_1

    .line 75
    move p2, v3

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    move p2, v2

    .line 78
    :goto_1
    cmpl-float p0, v1, p0

    .line 80
    if-lez p0, :cond_2

    .line 82
    move p0, v3

    .line 83
    goto :goto_2

    .line 84
    :cond_2
    move p0, v2

    .line 85
    :goto_2
    or-int/2addr p0, p2

    .line 86
    neg-float p2, p3

    .line 87
    cmpg-float p2, v4, p2

    .line 89
    if-gez p2, :cond_3

    .line 91
    move p2, v3

    .line 92
    goto :goto_3

    .line 93
    :cond_3
    move p2, v2

    .line 94
    :goto_3
    or-int/2addr p0, p2

    .line 95
    cmpl-float p1, v4, p1

    .line 97
    if-lez p1, :cond_4

    .line 99
    move v2, v3

    .line 100
    :cond_4
    or-int/2addr p0, v2

    .line 101
    return p0
.end method

.method public static final k(Landroidx/compose/ui/input/pointer/f0;)J
    .locals 2
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/input/pointer/t;->n(Landroidx/compose/ui/input/pointer/f0;Z)J

    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method public static final l(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 0
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Partial consumption has been deprecated. Use isConsumed instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "isConsumed"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final m(Landroidx/compose/ui/input/pointer/f0;)J
    .locals 2
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/input/pointer/t;->n(Landroidx/compose/ui/input/pointer/f0;Z)J

    .line 5
    move-result-wide v0

    .line 6
    return-wide v0
.end method

.method private static final n(Landroidx/compose/ui/input/pointer/f0;Z)J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 8
    move-result-wide v2

    .line 9
    invoke-static {v2, v3, v0, v1}, Lo0/g;->v(JJ)J

    .line 12
    move-result-wide v0

    .line 13
    if-nez p1, :cond_0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->c()J

    .line 29
    move-result-wide p0

    .line 30
    return-wide p0

    .line 31
    :cond_0
    return-wide v0
.end method

.method static synthetic o(Landroidx/compose/ui/input/pointer/f0;ZILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/input/pointer/t;->n(Landroidx/compose/ui/input/pointer/f0;Z)J

    .line 9
    move-result-wide p0

    .line 10
    return-wide p0
.end method

.method public static final p(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 4
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/input/pointer/t;->n(Landroidx/compose/ui/input/pointer/f0;Z)J

    .line 5
    move-result-wide v0

    .line 6
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->c()J

    .line 14
    move-result-wide v2

    .line 15
    invoke-static {v0, v1, v2, v3}, Lo0/g;->l(JJ)Z

    .line 18
    move-result p0

    .line 19
    xor-int/lit8 p0, p0, 0x1

    .line 21
    return p0
.end method

.method public static final q(Landroidx/compose/ui/input/pointer/f0;)Z
    .locals 5
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/input/pointer/t;->n(Landroidx/compose/ui/input/pointer/f0;Z)J

    .line 5
    move-result-wide v1

    .line 6
    sget-object p0, Lo0/g;->b:Lo0/g$a;

    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/g;->c()J

    .line 14
    move-result-wide v3

    .line 15
    invoke-static {v1, v2, v3, v4}, Lo0/g;->l(JJ)Z

    .line 18
    move-result p0

    .line 19
    xor-int/2addr p0, v0

    .line 20
    return p0
.end method

.method private static final r(Z)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method
