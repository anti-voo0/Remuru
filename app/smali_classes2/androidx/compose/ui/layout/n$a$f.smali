.class public final Landroidx/compose/ui/layout/n$a$f;
.super Ljava/lang/Object;
.source "ContentScale.kt"

# interfaces
.implements Landroidx/compose/ui/layout/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/layout/n$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContentScale.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentScale.kt\nandroidx/compose/ui/layout/ContentScale$Companion$Inside$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactorKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n57#2:164\n61#2:167\n60#3:165\n70#3:168\n53#3,3:170\n53#3,3:175\n23#4:166\n31#5:169\n31#5:174\n1#6:173\n*S KotlinDebug\n*F\n+ 1 ContentScale.kt\nandroidx/compose/ui/layout/ContentScale$Companion$Inside$1\n*L\n111#1:164\n111#1:167\n111#1:165\n111#1:168\n112#1:170,3\n114#1:175,3\n111#1:166\n112#1:169\n114#1:174\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "androidx/compose/ui/layout/n$a$f",
        "Landroidx/compose/ui/layout/n;",
        "Lo0/n;",
        "srcSize",
        "dstSize",
        "Landroidx/compose/ui/layout/h3;",
        "a",
        "(JJ)J",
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
        "SMAP\nContentScale.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentScale.kt\nandroidx/compose/ui/layout/ContentScale$Companion$Inside$1\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactorKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n57#2:164\n61#2:167\n60#3:165\n70#3:168\n53#3,3:170\n53#3,3:175\n23#4:166\n31#5:169\n31#5:174\n1#6:173\n*S KotlinDebug\n*F\n+ 1 ContentScale.kt\nandroidx/compose/ui/layout/ContentScale$Companion$Inside$1\n*L\n111#1:164\n111#1:167\n111#1:165\n111#1:168\n112#1:170,3\n114#1:175,3\n111#1:166\n112#1:169\n114#1:174\n*E\n"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(JJ)J
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v1, p1, v0

    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v1

    .line 10
    shr-long v2, p3, v0

    .line 12
    long-to-int v2, v2

    .line 13
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 16
    move-result v2

    .line 17
    cmpg-float v1, v1, v2

    .line 19
    const-wide v2, 0xffffffffL

    .line 24
    if-gtz v1, :cond_0

    .line 26
    and-long v4, p1, v2

    .line 28
    long-to-int v1, v4

    .line 29
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 32
    move-result v1

    .line 33
    and-long v4, p3, v2

    .line 35
    long-to-int v4, v4

    .line 36
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    move-result v4

    .line 40
    cmpg-float v1, v1, v4

    .line 42
    if-gtz v1, :cond_0

    .line 44
    const/high16 p1, 0x3f800000    # 1.0f

    .line 46
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result p2

    .line 50
    int-to-long p2, p2

    .line 51
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 54
    move-result p1

    .line 55
    int-to-long v4, p1

    .line 56
    shl-long p1, p2, v0

    .line 58
    and-long p3, v4, v2

    .line 60
    or-long/2addr p1, p3

    .line 61
    invoke-static {p1, p2}, Landroidx/compose/ui/layout/h3;->e(J)J

    .line 64
    return-wide p1

    .line 65
    :cond_0
    invoke-static {p1, p2, p3, p4}, Landroidx/compose/ui/layout/o;->b(JJ)F

    .line 68
    move-result p1

    .line 69
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 72
    move-result p2

    .line 73
    int-to-long p2, p2

    .line 74
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 77
    move-result p1

    .line 78
    int-to-long v4, p1

    .line 79
    shl-long p1, p2, v0

    .line 81
    and-long p3, v4, v2

    .line 83
    or-long/2addr p1, p3

    .line 84
    invoke-static {p1, p2}, Landroidx/compose/ui/layout/h3;->e(J)J

    .line 87
    return-wide p1
.end method
