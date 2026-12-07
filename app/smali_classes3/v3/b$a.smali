.class public final Lv3/b$a;
.super Ljava/lang/Object;
.source "SimpleSQLiteQuery.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0001H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\r\u001a\u000e\u0012\u0008\u0008\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000cH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lv3/b$a;",
        "",
        "<init>",
        "()V",
        "Lv3/f;",
        "statement",
        "",
        "index",
        "arg",
        "",
        "a",
        "(Lv3/f;ILjava/lang/Object;)V",
        "",
        "bindArgs",
        "b",
        "(Lv3/f;[Ljava/lang/Object;)V",
        "sqlite"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Lv3/f;ILjava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    invoke-interface {p1, p2}, Lv3/f;->M(I)V

    .line 6
    return-void

    .line 7
    :cond_0
    instance-of v0, p3, [B

    .line 9
    if-eqz v0, :cond_1

    .line 11
    check-cast p3, [B

    .line 13
    invoke-interface {p1, p2, p3}, Lv3/f;->J(I[B)V

    .line 16
    return-void

    .line 17
    :cond_1
    instance-of v0, p3, Ljava/lang/Float;

    .line 19
    if-eqz v0, :cond_2

    .line 21
    check-cast p3, Ljava/lang/Number;

    .line 23
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 26
    move-result p3

    .line 27
    float-to-double v0, p3

    .line 28
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->S(ID)V

    .line 31
    return-void

    .line 32
    :cond_2
    instance-of v0, p3, Ljava/lang/Double;

    .line 34
    if-eqz v0, :cond_3

    .line 36
    check-cast p3, Ljava/lang/Number;

    .line 38
    invoke-virtual {p3}, Ljava/lang/Number;->doubleValue()D

    .line 41
    move-result-wide v0

    .line 42
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->S(ID)V

    .line 45
    return-void

    .line 46
    :cond_3
    instance-of v0, p3, Ljava/lang/Long;

    .line 48
    if-eqz v0, :cond_4

    .line 50
    check-cast p3, Ljava/lang/Number;

    .line 52
    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    .line 55
    move-result-wide v0

    .line 56
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->G(IJ)V

    .line 59
    return-void

    .line 60
    :cond_4
    instance-of v0, p3, Ljava/lang/Integer;

    .line 62
    if-eqz v0, :cond_5

    .line 64
    check-cast p3, Ljava/lang/Number;

    .line 66
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 69
    move-result p3

    .line 70
    int-to-long v0, p3

    .line 71
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->G(IJ)V

    .line 74
    return-void

    .line 75
    :cond_5
    instance-of v0, p3, Ljava/lang/Short;

    .line 77
    if-eqz v0, :cond_6

    .line 79
    check-cast p3, Ljava/lang/Number;

    .line 81
    invoke-virtual {p3}, Ljava/lang/Number;->shortValue()S

    .line 84
    move-result p3

    .line 85
    int-to-long v0, p3

    .line 86
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->G(IJ)V

    .line 89
    return-void

    .line 90
    :cond_6
    instance-of v0, p3, Ljava/lang/Byte;

    .line 92
    if-eqz v0, :cond_7

    .line 94
    check-cast p3, Ljava/lang/Number;

    .line 96
    invoke-virtual {p3}, Ljava/lang/Number;->byteValue()B

    .line 99
    move-result p3

    .line 100
    int-to-long v0, p3

    .line 101
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->G(IJ)V

    .line 104
    return-void

    .line 105
    :cond_7
    instance-of v0, p3, Ljava/lang/String;

    .line 107
    if-eqz v0, :cond_8

    .line 109
    check-cast p3, Ljava/lang/String;

    .line 111
    invoke-interface {p1, p2, p3}, Lv3/f;->E1(ILjava/lang/String;)V

    .line 114
    return-void

    .line 115
    :cond_8
    instance-of v0, p3, Ljava/lang/Boolean;

    .line 117
    if-eqz v0, :cond_a

    .line 119
    check-cast p3, Ljava/lang/Boolean;

    .line 121
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 124
    move-result p3

    .line 125
    if-eqz p3, :cond_9

    .line 127
    const-wide/16 v0, 0x1

    .line 129
    goto :goto_0

    .line 130
    :cond_9
    const-wide/16 v0, 0x0

    .line 132
    :goto_0
    invoke-interface {p1, p2, v0, v1}, Lv3/f;->G(IJ)V

    .line 135
    return-void

    .line 136
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 138
    new-instance v0, Ljava/lang/StringBuilder;

    .line 140
    const-string v1, "Cannot bind "

    .line 142
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 148
    const-string p3, " at index "

    .line 150
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 156
    const-string p2, " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String"

    .line 158
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    move-result-object p2

    .line 165
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 168
    throw p1
.end method


# virtual methods
.method public final b(Lv3/f;[Ljava/lang/Object;)V
    .locals 3
    .param p1    # Lv3/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .prologue
    .line 1
    const-string v0, "statement"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-nez p2, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    array-length v0, p2

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_1

    .line 13
    aget-object v2, p2, v1

    .line 15
    add-int/lit8 v1, v1, 0x1

    .line 17
    invoke-direct {p0, p1, v1, v2}, Lv3/b$a;->a(Lv3/f;ILjava/lang/Object;)V

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    return-void
.end method
