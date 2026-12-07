.class final Landroidx/compose/foundation/layout/x;
.super Landroidx/compose/ui/g0$d;
.source "AspectRatio.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,240:1\n54#2:241\n59#2:243\n85#3:242\n90#3:244\n80#3:252\n80#3:255\n80#3:258\n80#3:261\n27#4:245\n27#4:246\n27#4:247\n27#4:248\n27#4:250\n27#4:253\n27#4:256\n27#4:259\n1#5:249\n30#6:251\n30#6:254\n30#6:257\n30#6:260\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n*L\n115#1:241\n115#1:243\n115#1:242\n115#1:244\n192#1:252\n205#1:255\n217#1:258\n228#1:261\n128#1:245\n138#1:246\n148#1:247\n158#1:248\n189#1:250\n202#1:253\n214#1:256\n225#1:259\n192#1:251\n205#1:254\n217#1:257\n228#1:260\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0014\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u000e\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u001b\u0010\u0011\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\n*\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u000fJ#\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J#\u0010\u001e\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008 \u0010\u001fJ#\u0010\"\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\"\u0010\u001fJ#\u0010#\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008#\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/x;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/g0$d;",
        "",
        "aspectRatio",
        "",
        "matchHeightConstraintsFirst",
        "<init>",
        "(FZ)V",
        "Landroidx/compose/ui/unit/c;",
        "Landroidx/compose/ui/unit/v;",
        "hc",
        "(J)J",
        "enforceConstraints",
        "oc",
        "(JZ)J",
        "nc",
        "qc",
        "pc",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/layout/b0;",
        "Landroidx/compose/ui/layout/a0;",
        "",
        "height",
        "Y",
        "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I",
        "b0",
        "width",
        "q0",
        "j0",
        "p",
        "F",
        "ic",
        "()F",
        "lc",
        "(F)V",
        "q",
        "Z",
        "jc",
        "()Z",
        "mc",
        "(Z)V",
        "foundation-layout"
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
        "SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,240:1\n54#2:241\n59#2:243\n85#3:242\n90#3:244\n80#3:252\n80#3:255\n80#3:258\n80#3:261\n27#4:245\n27#4:246\n27#4:247\n27#4:248\n27#4:250\n27#4:253\n27#4:256\n27#4:259\n1#5:249\n30#6:251\n30#6:254\n30#6:257\n30#6:260\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n*L\n115#1:241\n115#1:243\n115#1:242\n115#1:244\n192#1:252\n205#1:255\n217#1:258\n228#1:261\n128#1:245\n138#1:246\n148#1:247\n158#1:248\n189#1:250\n202#1:253\n214#1:256\n225#1:259\n192#1:251\n205#1:254\n217#1:257\n228#1:260\n*E\n"
    }
.end annotation


# instance fields
.field private p:F

.field private q:Z


# direct methods
.method public constructor <init>(FZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/layout/x;->q:Z

    .line 8
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/x;->kc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final hc(J)J
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/x;->q:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_7

    .line 7
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->oc(JZ)J

    .line 10
    move-result-wide v3

    .line 11
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 13
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 16
    move-result v5

    .line 17
    if-nez v5, :cond_0

    .line 19
    return-wide v3

    .line 20
    :cond_0
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->nc(JZ)J

    .line 23
    move-result-wide v3

    .line 24
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 27
    move-result v5

    .line 28
    if-nez v5, :cond_1

    .line 30
    return-wide v3

    .line 31
    :cond_1
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->qc(JZ)J

    .line 34
    move-result-wide v3

    .line 35
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 38
    move-result v5

    .line 39
    if-nez v5, :cond_2

    .line 41
    return-wide v3

    .line 42
    :cond_2
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->pc(JZ)J

    .line 45
    move-result-wide v2

    .line 46
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_3

    .line 52
    return-wide v2

    .line 53
    :cond_3
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->oc(JZ)J

    .line 56
    move-result-wide v2

    .line 57
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_4

    .line 63
    return-wide v2

    .line 64
    :cond_4
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->nc(JZ)J

    .line 67
    move-result-wide v2

    .line 68
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_5

    .line 74
    return-wide v2

    .line 75
    :cond_5
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->qc(JZ)J

    .line 78
    move-result-wide v2

    .line 79
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_6

    .line 85
    return-wide v2

    .line 86
    :cond_6
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->pc(JZ)J

    .line 89
    move-result-wide p1

    .line 90
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_f

    .line 96
    return-wide p1

    .line 97
    :cond_7
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->nc(JZ)J

    .line 100
    move-result-wide v3

    .line 101
    sget-object v0, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 103
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 106
    move-result v5

    .line 107
    if-nez v5, :cond_8

    .line 109
    return-wide v3

    .line 110
    :cond_8
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->oc(JZ)J

    .line 113
    move-result-wide v3

    .line 114
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 117
    move-result v5

    .line 118
    if-nez v5, :cond_9

    .line 120
    return-wide v3

    .line 121
    :cond_9
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->pc(JZ)J

    .line 124
    move-result-wide v3

    .line 125
    invoke-static {v0, v3, v4}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 128
    move-result v5

    .line 129
    if-nez v5, :cond_a

    .line 131
    return-wide v3

    .line 132
    :cond_a
    invoke-direct {p0, p1, p2, v2}, Landroidx/compose/foundation/layout/x;->qc(JZ)J

    .line 135
    move-result-wide v2

    .line 136
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 139
    move-result v4

    .line 140
    if-nez v4, :cond_b

    .line 142
    return-wide v2

    .line 143
    :cond_b
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->nc(JZ)J

    .line 146
    move-result-wide v2

    .line 147
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 150
    move-result v4

    .line 151
    if-nez v4, :cond_c

    .line 153
    return-wide v2

    .line 154
    :cond_c
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->oc(JZ)J

    .line 157
    move-result-wide v2

    .line 158
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 161
    move-result v4

    .line 162
    if-nez v4, :cond_d

    .line 164
    return-wide v2

    .line 165
    :cond_d
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->pc(JZ)J

    .line 168
    move-result-wide v2

    .line 169
    invoke-static {v0, v2, v3}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 172
    move-result v4

    .line 173
    if-nez v4, :cond_e

    .line 175
    return-wide v2

    .line 176
    :cond_e
    invoke-direct {p0, p1, p2, v1}, Landroidx/compose/foundation/layout/x;->qc(JZ)J

    .line 179
    move-result-wide p1

    .line 180
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_f

    .line 186
    return-wide p1

    .line 187
    :cond_f
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 189
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 195
    move-result-wide p1

    .line 196
    return-wide p1
.end method

.method private static final kc(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method private final nc(JZ)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 4
    move-result v0

    .line 5
    const v1, 0x7fffffff

    .line 8
    if-eq v0, v1, :cond_1

    .line 10
    int-to-float v1, v0

    .line 11
    iget v2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 13
    mul-float/2addr v1, v2

    .line 14
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 17
    move-result v1

    .line 18
    if-lez v1, :cond_1

    .line 20
    if-eqz p3, :cond_0

    .line 22
    invoke-static {p1, p2, v1, v0}, Landroidx/compose/foundation/layout/v;->c(JII)Z

    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 28
    :cond_0
    int-to-long p1, v1

    .line 29
    const/16 p3, 0x20

    .line 31
    shl-long/2addr p1, p3

    .line 32
    int-to-long v0, v0

    .line 33
    const-wide v2, 0xffffffffL

    .line 38
    and-long/2addr v0, v2

    .line 39
    or-long/2addr p1, v0

    .line 40
    return-wide p1

    .line 41
    :cond_1
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 49
    move-result-wide p1

    .line 50
    return-wide p1
.end method

.method private final oc(JZ)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 4
    move-result v0

    .line 5
    const v1, 0x7fffffff

    .line 8
    if-eq v0, v1, :cond_1

    .line 10
    int-to-float v1, v0

    .line 11
    iget v2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 13
    div-float/2addr v1, v2

    .line 14
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 17
    move-result v1

    .line 18
    if-lez v1, :cond_1

    .line 20
    if-eqz p3, :cond_0

    .line 22
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/foundation/layout/v;->c(JII)Z

    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 28
    :cond_0
    int-to-long p1, v0

    .line 29
    const/16 p3, 0x20

    .line 31
    shl-long/2addr p1, p3

    .line 32
    int-to-long v0, v1

    .line 33
    const-wide v2, 0xffffffffL

    .line 38
    and-long/2addr v0, v2

    .line 39
    or-long/2addr p1, v0

    .line 40
    return-wide p1

    .line 41
    :cond_1
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 49
    move-result-wide p1

    .line 50
    return-wide p1
.end method

.method private final pc(JZ)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 4
    move-result v0

    .line 5
    int-to-float v1, v0

    .line 6
    iget v2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 8
    mul-float/2addr v1, v2

    .line 9
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_1

    .line 15
    if-eqz p3, :cond_0

    .line 17
    invoke-static {p1, p2, v1, v0}, Landroidx/compose/foundation/layout/v;->c(JII)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    :cond_0
    int-to-long p1, v1

    .line 24
    const/16 p3, 0x20

    .line 26
    shl-long/2addr p1, p3

    .line 27
    int-to-long v0, v0

    .line 28
    const-wide v2, 0xffffffffL

    .line 33
    and-long/2addr v0, v2

    .line 34
    or-long/2addr p1, v0

    .line 35
    return-wide p1

    .line 36
    :cond_1
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 44
    move-result-wide p1

    .line 45
    return-wide p1
.end method

.method private final qc(JZ)J
    .locals 4

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 4
    move-result v0

    .line 5
    int-to-float v1, v0

    .line 6
    iget v2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 8
    div-float/2addr v1, v2

    .line 9
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_1

    .line 15
    if-eqz p3, :cond_0

    .line 17
    invoke-static {p1, p2, v0, v1}, Landroidx/compose/foundation/layout/v;->c(JII)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    :cond_0
    int-to-long p1, v0

    .line 24
    const/16 p3, 0x20

    .line 26
    shl-long/2addr p1, p3

    .line 27
    int-to-long v0, v1

    .line 28
    const-wide v2, 0xffffffffL

    .line 33
    and-long/2addr v0, v2

    .line 34
    or-long/2addr p1, v0

    .line 35
    return-wide p1

    .line 36
    :cond_1
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 44
    move-result-wide p1

    .line 45
    return-wide p1
.end method


# virtual methods
.method public Y(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const p1, 0x7fffffff

    .line 4
    if-eq p3, p1, :cond_0

    .line 6
    int-to-float p1, p3

    .line 7
    iget p2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 9
    mul-float/2addr p1, p2

    .line 10
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->U0(I)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public b0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const p1, 0x7fffffff

    .line 4
    if-eq p3, p1, :cond_0

    .line 6
    int-to-float p1, p3

    .line 7
    iget p2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 9
    mul-float/2addr p1, p2

    .line 10
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->Y0(I)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p3, p4}, Landroidx/compose/foundation/layout/x;->hc(J)J

    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 7
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/h;->a(Landroidx/compose/ui/unit/v$a;J)Z

    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 13
    sget-object p3, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 15
    const/16 p4, 0x20

    .line 17
    shr-long v2, v0, p4

    .line 19
    long-to-int p4, v2

    .line 20
    const-wide v2, 0xffffffffL

    .line 25
    and-long/2addr v0, v2

    .line 26
    long-to-int v0, v0

    .line 27
    invoke-virtual {p3, p4, v0}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 30
    move-result-wide p3

    .line 31
    :cond_0
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 38
    move-result v1

    .line 39
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 42
    move-result v2

    .line 43
    new-instance v4, Landroidx/compose/foundation/layout/w;

    .line 45
    invoke-direct {v4, p2}, Landroidx/compose/foundation/layout/w;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v3, 0x0

    .line 50
    const/4 v5, 0x4

    .line 51
    move-object v0, p1

    .line 52
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 55
    move-result-object p1

    .line 56
    return-object p1
.end method

.method public final ic()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 3
    return v0
.end method

.method public j0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const p1, 0x7fffffff

    .line 4
    if-eq p3, p1, :cond_0

    .line 6
    int-to-float p1, p3

    .line 7
    iget p2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 9
    div-float/2addr p1, p2

    .line 10
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->r0(I)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final jc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/layout/x;->q:Z

    .line 3
    return v0
.end method

.method public final lc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 3
    return-void
.end method

.method public final mc(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/layout/x;->q:Z

    .line 3
    return-void
.end method

.method public q0(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const p1, 0x7fffffff

    .line 4
    if-eq p3, p1, :cond_0

    .line 6
    int-to-float p1, p3

    .line 7
    iget p2, p0, Landroidx/compose/foundation/layout/x;->p:F

    .line 9
    div-float/2addr p1, p2

    .line 10
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    invoke-interface {p2, p3}, Landroidx/compose/ui/layout/a0;->K0(I)I

    .line 18
    move-result p1

    .line 19
    return p1
.end method
