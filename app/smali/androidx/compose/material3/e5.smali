.class public final Landroidx/compose/material3/e5;
.super Ljava/lang/Object;
.source "Chip.kt"


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2969:1\n646#2:2970\n635#2:2971\n646#2:2972\n635#2:2973\n646#2:2974\n635#2:2975\n646#2:2976\n635#2:2977\n646#2:2978\n635#2:2979\n646#2:2980\n635#2:2981\n646#2:2982\n635#2:2983\n646#2:2984\n635#2:2985\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipColors\n*L\n2643#1:2970\n2643#1:2971\n2644#1:2972\n2644#1:2973\n2645#1:2974\n2645#1:2975\n2646#1:2976\n2646#1:2977\n2647#1:2978\n2647#1:2979\n2648#1:2980\n2648#1:2981\n2649#1:2982\n2649#1:2983\n2650#1:2984\n2650#1:2985\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u000e\u0008\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ]\u0010\r\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00022\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\u0008\u0008\u0002\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0012J\u001a\u0010\u0017\u001a\u00020\u000f2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u001c\u001a\u0004\u0008\u001f\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u001c\u001a\u0004\u0008!\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001c\u001a\u0004\u0008\"\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008#\u0010\u001c\u001a\u0004\u0008#\u0010\u001eR\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010\u001c\u001a\u0004\u0008$\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010\u001c\u001a\u0004\u0008%\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010\u001c\u001a\u0004\u0008&\u0010\u001e\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/material3/e5;",
        "",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "labelColor",
        "leadingIconContentColor",
        "trailingIconContentColor",
        "disabledContainerColor",
        "disabledLabelColor",
        "disabledLeadingIconContentColor",
        "disabledTrailingIconContentColor",
        "<init>",
        "(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "b",
        "(JJJJJJJJ)Landroidx/compose/material3/e5;",
        "",
        "enabled",
        "a",
        "(Z)J",
        "l",
        "m",
        "n",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "J",
        "d",
        "()J",
        "i",
        "c",
        "j",
        "k",
        "e",
        "f",
        "g",
        "h",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,2969:1\n646#2:2970\n635#2:2971\n646#2:2972\n635#2:2973\n646#2:2974\n635#2:2975\n646#2:2976\n635#2:2977\n646#2:2978\n635#2:2979\n646#2:2980\n635#2:2981\n646#2:2982\n635#2:2983\n646#2:2984\n635#2:2985\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipColors\n*L\n2643#1:2970\n2643#1:2971\n2644#1:2972\n2644#1:2973\n2645#1:2974\n2645#1:2975\n2646#1:2976\n2646#1:2977\n2647#1:2978\n2647#1:2979\n2648#1:2980\n2648#1:2981\n2649#1:2982\n2649#1:2983\n2650#1:2984\n2650#1:2985\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I


# instance fields
.field private final a:J

.field private final b:J

.field private final c:J

.field private final d:J

.field private final e:J

.field private final f:J

.field private final g:J

.field private final h:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(JJJJJJJJ)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Landroidx/compose/material3/e5;->a:J

    .line 4
    iput-wide p3, p0, Landroidx/compose/material3/e5;->b:J

    .line 5
    iput-wide p5, p0, Landroidx/compose/material3/e5;->c:J

    .line 6
    iput-wide p7, p0, Landroidx/compose/material3/e5;->d:J

    .line 7
    iput-wide p9, p0, Landroidx/compose/material3/e5;->e:J

    .line 8
    iput-wide p11, p0, Landroidx/compose/material3/e5;->f:J

    .line 9
    iput-wide p13, p0, Landroidx/compose/material3/e5;->g:J

    move-wide p1, p15

    .line 10
    iput-wide p1, p0, Landroidx/compose/material3/e5;->h:J

    return-void
.end method

.method public synthetic constructor <init>(JJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p16}, Landroidx/compose/material3/e5;-><init>(JJJJJJJJ)V

    return-void
.end method

.method public static synthetic c(Landroidx/compose/material3/e5;JJJJJJJJILjava/lang/Object;)Landroidx/compose/material3/e5;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p17

    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 7
    if-eqz v2, :cond_0

    .line 9
    iget-wide v2, v0, Landroidx/compose/material3/e5;->a:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide/from16 v2, p1

    .line 14
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 16
    if-eqz v4, :cond_1

    .line 18
    iget-wide v4, v0, Landroidx/compose/material3/e5;->b:J

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-wide/from16 v4, p3

    .line 23
    :goto_1
    and-int/lit8 v6, v1, 0x4

    .line 25
    if-eqz v6, :cond_2

    .line 27
    iget-wide v6, v0, Landroidx/compose/material3/e5;->c:J

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    move-wide/from16 v6, p5

    .line 32
    :goto_2
    and-int/lit8 v8, v1, 0x8

    .line 34
    if-eqz v8, :cond_3

    .line 36
    iget-wide v8, v0, Landroidx/compose/material3/e5;->d:J

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    move-wide/from16 v8, p7

    .line 41
    :goto_3
    and-int/lit8 v10, v1, 0x10

    .line 43
    if-eqz v10, :cond_4

    .line 45
    iget-wide v10, v0, Landroidx/compose/material3/e5;->e:J

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move-wide/from16 v10, p9

    .line 50
    :goto_4
    and-int/lit8 v12, v1, 0x20

    .line 52
    if-eqz v12, :cond_5

    .line 54
    iget-wide v12, v0, Landroidx/compose/material3/e5;->f:J

    .line 56
    goto :goto_5

    .line 57
    :cond_5
    move-wide/from16 v12, p11

    .line 59
    :goto_5
    and-int/lit8 v14, v1, 0x40

    .line 61
    if-eqz v14, :cond_6

    .line 63
    iget-wide v14, v0, Landroidx/compose/material3/e5;->g:J

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    move-wide/from16 v14, p13

    .line 68
    :goto_6
    and-int/lit16 v1, v1, 0x80

    .line 70
    if-eqz v1, :cond_7

    .line 72
    move-wide/from16 v16, v2

    .line 74
    iget-wide v1, v0, Landroidx/compose/material3/e5;->h:J

    .line 76
    move-wide/from16 p16, v1

    .line 78
    move-wide/from16 p2, v16

    .line 80
    :goto_7
    move-object/from16 p1, v0

    .line 82
    move-wide/from16 p4, v4

    .line 84
    move-wide/from16 p6, v6

    .line 86
    move-wide/from16 p8, v8

    .line 88
    move-wide/from16 p10, v10

    .line 90
    move-wide/from16 p12, v12

    .line 92
    move-wide/from16 p14, v14

    .line 94
    goto :goto_8

    .line 95
    :cond_7
    move-wide/from16 p16, p15

    .line 97
    move-wide/from16 p2, v2

    .line 99
    goto :goto_7

    .line 100
    :goto_8
    invoke-virtual/range {p1 .. p17}, Landroidx/compose/material3/e5;->b(JJJJJJJJ)Landroidx/compose/material3/e5;

    .line 103
    move-result-object v0

    .line 104
    return-object v0
.end method


# virtual methods
.method public final a(Z)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/compose/material3/e5;->a:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/compose/material3/e5;->e:J

    .line 8
    return-wide v0
.end method

.method public final b(JJJJJJJJ)Landroidx/compose/material3/e5;
    .locals 22
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const-wide/16 v1, 0x10

    .line 5
    cmp-long v3, p1, v1

    .line 7
    if-eqz v3, :cond_0

    .line 9
    move-wide/from16 v6, p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v3, v0, Landroidx/compose/material3/e5;->a:J

    .line 14
    move-wide v6, v3

    .line 15
    :goto_0
    cmp-long v3, p3, v1

    .line 17
    if-eqz v3, :cond_1

    .line 19
    move-wide/from16 v8, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-wide v3, v0, Landroidx/compose/material3/e5;->b:J

    .line 24
    move-wide v8, v3

    .line 25
    :goto_1
    cmp-long v3, p5, v1

    .line 27
    if-eqz v3, :cond_2

    .line 29
    move-wide/from16 v10, p5

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    iget-wide v3, v0, Landroidx/compose/material3/e5;->c:J

    .line 34
    move-wide v10, v3

    .line 35
    :goto_2
    cmp-long v3, p7, v1

    .line 37
    if-eqz v3, :cond_3

    .line 39
    move-wide/from16 v12, p7

    .line 41
    goto :goto_3

    .line 42
    :cond_3
    iget-wide v3, v0, Landroidx/compose/material3/e5;->d:J

    .line 44
    move-wide v12, v3

    .line 45
    :goto_3
    cmp-long v3, p9, v1

    .line 47
    if-eqz v3, :cond_4

    .line 49
    move-wide/from16 v14, p9

    .line 51
    goto :goto_4

    .line 52
    :cond_4
    iget-wide v3, v0, Landroidx/compose/material3/e5;->e:J

    .line 54
    move-wide v14, v3

    .line 55
    :goto_4
    cmp-long v3, p11, v1

    .line 57
    if-eqz v3, :cond_5

    .line 59
    move-wide/from16 v16, p11

    .line 61
    goto :goto_5

    .line 62
    :cond_5
    iget-wide v3, v0, Landroidx/compose/material3/e5;->f:J

    .line 64
    move-wide/from16 v16, v3

    .line 66
    :goto_5
    cmp-long v3, p13, v1

    .line 68
    if-eqz v3, :cond_6

    .line 70
    move-wide/from16 v18, p13

    .line 72
    goto :goto_6

    .line 73
    :cond_6
    iget-wide v3, v0, Landroidx/compose/material3/e5;->g:J

    .line 75
    move-wide/from16 v18, v3

    .line 77
    :goto_6
    cmp-long v1, p15, v1

    .line 79
    if-eqz v1, :cond_7

    .line 81
    move-wide/from16 v20, p15

    .line 83
    goto :goto_7

    .line 84
    :cond_7
    iget-wide v1, v0, Landroidx/compose/material3/e5;->h:J

    .line 86
    move-wide/from16 v20, v1

    .line 88
    :goto_7
    new-instance v5, Landroidx/compose/material3/e5;

    .line 90
    invoke-direct/range {v5 .. v21}, Landroidx/compose/material3/e5;-><init>(JJJJJJJJ)V

    .line 93
    return-object v5
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->a:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->e:J

    .line 3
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
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_a

    .line 8
    instance-of v2, p1, Landroidx/compose/material3/e5;

    .line 10
    if-nez v2, :cond_1

    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-wide v2, p0, Landroidx/compose/material3/e5;->a:J

    .line 15
    check-cast p1, Landroidx/compose/material3/e5;

    .line 17
    iget-wide v4, p1, Landroidx/compose/material3/e5;->a:J

    .line 19
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_2

    .line 25
    return v1

    .line 26
    :cond_2
    iget-wide v2, p0, Landroidx/compose/material3/e5;->b:J

    .line 28
    iget-wide v4, p1, Landroidx/compose/material3/e5;->b:J

    .line 30
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_3

    .line 36
    return v1

    .line 37
    :cond_3
    iget-wide v2, p0, Landroidx/compose/material3/e5;->c:J

    .line 39
    iget-wide v4, p1, Landroidx/compose/material3/e5;->c:J

    .line 41
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_4

    .line 47
    return v1

    .line 48
    :cond_4
    iget-wide v2, p0, Landroidx/compose/material3/e5;->d:J

    .line 50
    iget-wide v4, p1, Landroidx/compose/material3/e5;->d:J

    .line 52
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 55
    move-result v2

    .line 56
    if-nez v2, :cond_5

    .line 58
    return v1

    .line 59
    :cond_5
    iget-wide v2, p0, Landroidx/compose/material3/e5;->e:J

    .line 61
    iget-wide v4, p1, Landroidx/compose/material3/e5;->e:J

    .line 63
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 66
    move-result v2

    .line 67
    if-nez v2, :cond_6

    .line 69
    return v1

    .line 70
    :cond_6
    iget-wide v2, p0, Landroidx/compose/material3/e5;->f:J

    .line 72
    iget-wide v4, p1, Landroidx/compose/material3/e5;->f:J

    .line 74
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 77
    move-result v2

    .line 78
    if-nez v2, :cond_7

    .line 80
    return v1

    .line 81
    :cond_7
    iget-wide v2, p0, Landroidx/compose/material3/e5;->g:J

    .line 83
    iget-wide v4, p1, Landroidx/compose/material3/e5;->g:J

    .line 85
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 88
    move-result v2

    .line 89
    if-nez v2, :cond_8

    .line 91
    return v1

    .line 92
    :cond_8
    iget-wide v2, p0, Landroidx/compose/material3/e5;->h:J

    .line 94
    iget-wide v4, p1, Landroidx/compose/material3/e5;->h:J

    .line 96
    invoke-static {v2, v3, v4, v5}, Lkotlin/ULong;->o(JJ)Z

    .line 99
    move-result p1

    .line 100
    if-nez p1, :cond_9

    .line 102
    return v1

    .line 103
    :cond_9
    return v0

    .line 104
    :cond_a
    :goto_0
    return v1
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->f:J

    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->g:J

    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->h:J

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->a:J

    .line 3
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Landroidx/compose/material3/e5;->b:J

    .line 12
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 15
    move-result v0

    .line 16
    iget-wide v2, p0, Landroidx/compose/material3/e5;->c:J

    .line 18
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 21
    move-result v0

    .line 22
    iget-wide v2, p0, Landroidx/compose/material3/e5;->d:J

    .line 24
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 27
    move-result v0

    .line 28
    iget-wide v2, p0, Landroidx/compose/material3/e5;->e:J

    .line 30
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 33
    move-result v0

    .line 34
    iget-wide v2, p0, Landroidx/compose/material3/e5;->f:J

    .line 36
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 39
    move-result v0

    .line 40
    iget-wide v2, p0, Landroidx/compose/material3/e5;->g:J

    .line 42
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/animation/d1;->a(JII)I

    .line 45
    move-result v0

    .line 46
    iget-wide v1, p0, Landroidx/compose/material3/e5;->h:J

    .line 48
    invoke-static {v1, v2}, Lkotlin/ULong;->u(J)I

    .line 51
    move-result v1

    .line 52
    add-int/2addr v1, v0

    .line 53
    return v1
.end method

.method public final i()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->b:J

    .line 3
    return-wide v0
.end method

.method public final j()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->c:J

    .line 3
    return-wide v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/e5;->d:J

    .line 3
    return-wide v0
.end method

.method public final l(Z)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/compose/material3/e5;->b:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/compose/material3/e5;->f:J

    .line 8
    return-wide v0
.end method

.method public final m(Z)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/compose/material3/e5;->c:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/compose/material3/e5;->g:J

    .line 8
    return-wide v0
.end method

.method public final n(Z)J
    .locals 2
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Landroidx/compose/material3/e5;->d:J

    .line 5
    return-wide v0

    .line 6
    :cond_0
    iget-wide v0, p0, Landroidx/compose/material3/e5;->h:J

    .line 8
    return-wide v0
.end method
