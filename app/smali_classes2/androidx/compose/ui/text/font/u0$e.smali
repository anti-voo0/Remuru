.class public final Landroidx/compose/ui/text/font/u0$e;
.super Ljava/lang/Object;
.source "FontVariation.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/text/font/u0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,352:1\n12797#2,3:353\n3829#2:358\n4344#2,2:359\n118#3,2:356\n121#3:361\n*S KotlinDebug\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n*L\n58#1:353,3\n60#1:358\n60#1:359,2\n59#1:356,2\n59#1:361\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0008\u0008\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0013\u001a\u0004\u0008\u000f\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/u0$e;",
        "",
        "",
        "Landroidx/compose/ui/text/font/u0$a;",
        "settings",
        "<init>",
        "([Landroidx/compose/ui/text/font/u0$a;)V",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "a",
        "Ljava/util/List;",
        "b",
        "()Ljava/util/List;",
        "Z",
        "()Z",
        "needsDensity",
        "ui-text"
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
        "SMAP\nFontVariation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,352:1\n12797#2,3:353\n3829#2:358\n4344#2,2:359\n118#3,2:356\n121#3:361\n*S KotlinDebug\n*F\n+ 1 FontVariation.kt\nandroidx/compose/ui/text/font/FontVariation$Settings\n*L\n58#1:353,3\n60#1:358\n60#1:359,2\n59#1:356,2\n59#1:361\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/font/u0$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public varargs constructor <init>([Landroidx/compose/ui/text/font/u0$a;)V
    .locals 13
    .param p1    # [Landroidx/compose/ui/text/font/u0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    array-length v0, p1

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    move v3, v2

    .line 8
    :goto_0
    if-ge v2, v0, :cond_7

    .line 10
    aget-object v4, p1, v2

    .line 12
    invoke-interface {v4}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 15
    move-result-object v5

    .line 16
    array-length v6, p1

    .line 17
    move v7, v1

    .line 18
    move v8, v7

    .line 19
    :goto_1
    if-ge v7, v6, :cond_1

    .line 21
    aget-object v9, p1, v7

    .line 23
    invoke-interface {v9}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 26
    move-result-object v9

    .line 27
    invoke-static {v9, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v9

    .line 31
    if-eqz v9, :cond_0

    .line 33
    add-int/lit8 v8, v8, 0x1

    .line 35
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 v6, 0x1

    .line 39
    if-ne v8, v6, :cond_2

    .line 41
    goto :goto_3

    .line 42
    :cond_2
    const-string v7, "\'"

    .line 44
    const-string v8, "\' must be unique. Actual ["

    .line 46
    invoke-static {v7, v5, v8}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    move-result-object v7

    .line 50
    new-instance v8, Ljava/util/ArrayList;

    .line 52
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 55
    array-length v9, p1

    .line 56
    move v10, v1

    .line 57
    :goto_2
    if-ge v10, v9, :cond_4

    .line 59
    aget-object v11, p1, v10

    .line 61
    invoke-interface {v11}, Landroidx/compose/ui/text/font/u0$a;->a()Ljava/lang/String;

    .line 64
    move-result-object v12

    .line 65
    invoke-static {v12, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    move-result v12

    .line 69
    if-eqz v12, :cond_3

    .line 71
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 74
    :cond_3
    add-int/lit8 v10, v10, 0x1

    .line 76
    goto :goto_2

    .line 77
    :cond_4
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    const/16 v5, 0x5d

    .line 82
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    move-result-object v5

    .line 89
    invoke-static {v5}, Lz0/a;->e(Ljava/lang/String;)V

    .line 92
    :goto_3
    if-nez v3, :cond_6

    .line 94
    invoke-interface {v4}, Landroidx/compose/ui/text/font/u0$a;->b()Z

    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_5

    .line 100
    goto :goto_4

    .line 101
    :cond_5
    move v3, v1

    .line 102
    goto :goto_5

    .line 103
    :cond_6
    :goto_4
    move v3, v6

    .line 104
    :goto_5
    add-int/lit8 v2, v2, 0x1

    .line 106
    goto :goto_0

    .line 107
    :cond_7
    invoke-static {p1}, Lkotlin/collections/ArraysKt;->cz([Ljava/lang/Object;)Ljava/util/List;

    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, Landroidx/compose/ui/text/font/u0$e;->a:Ljava/util/List;

    .line 113
    iput-boolean v3, p0, Landroidx/compose/ui/text/font/u0$e;->b:Z

    .line 115
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/text/font/u0$e;->b:Z

    .line 3
    return v0
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/font/u0$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/u0$e;->a:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/ui/text/font/u0$e;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/compose/ui/text/font/u0$e;->a:Ljava/util/List;

    .line 13
    check-cast p1, Landroidx/compose/ui/text/font/u0$e;

    .line 15
    iget-object p1, p1, Landroidx/compose/ui/text/font/u0$e;->a:Ljava/util/List;

    .line 17
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/u0$e;->a:Ljava/util/List;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
