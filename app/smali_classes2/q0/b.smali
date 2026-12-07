.class public final Lq0/b;
.super Ljava/lang/Object;
.source "HapticFeedbackType.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq0/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\t\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u00a8\u0006\u0011"
    }
    d2 = {
        "Lq0/b;",
        "",
        "",
        "value",
        "b",
        "(I)I",
        "",
        "f",
        "(I)Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "I",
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

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation


# static fields
.field public static final b:Lq0/b$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lq0/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lq0/b;->b:Lq0/b$a;

    .line 8
    return-void
.end method

.method private synthetic constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lq0/b;->a:I

    .line 6
    return-void
.end method

.method public static final synthetic a(I)Lq0/b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lq0/b;

    .line 3
    invoke-direct {v0, p0}, Lq0/b;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static b(I)I
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static c(ILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Lq0/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lq0/b;

    .line 9
    iget p1, p1, Lq0/b;->a:I

    .line 11
    if-eq p0, p1, :cond_1

    .line 13
    return v1

    .line 14
    :cond_1
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public static final d(II)Z
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public static e(I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static f(I)Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lq0/b;->b:Lq0/b$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    sget-object v1, Lq0/d;->a:Lq0/d;

    .line 8
    invoke-virtual {v1}, Lq0/d;->a()I

    .line 11
    move-result v2

    .line 12
    if-ne p0, v2, :cond_0

    .line 14
    const-string p0, "Confirm"

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-virtual {v1}, Lq0/d;->b()I

    .line 23
    move-result v2

    .line 24
    if-ne p0, v2, :cond_1

    .line 26
    const-string p0, "ContextClick"

    .line 28
    return-object p0

    .line 29
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    invoke-virtual {v1}, Lq0/d;->c()I

    .line 35
    move-result v2

    .line 36
    if-ne p0, v2, :cond_2

    .line 38
    const-string p0, "GestureEnd"

    .line 40
    return-object p0

    .line 41
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-virtual {v1}, Lq0/d;->d()I

    .line 47
    move-result v2

    .line 48
    if-ne p0, v2, :cond_3

    .line 50
    const-string p0, "GestureThresholdActivate"

    .line 52
    return-object p0

    .line 53
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-virtual {v1}, Lq0/d;->e()I

    .line 59
    move-result v2

    .line 60
    if-ne p0, v2, :cond_4

    .line 62
    const-string p0, "KeyboardTap"

    .line 64
    return-object p0

    .line 65
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    invoke-virtual {v1}, Lq0/d;->f()I

    .line 71
    move-result v2

    .line 72
    if-ne p0, v2, :cond_5

    .line 74
    const-string p0, "LongPress"

    .line 76
    return-object p0

    .line 77
    :cond_5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    invoke-virtual {v1}, Lq0/d;->g()I

    .line 83
    move-result v2

    .line 84
    if-ne p0, v2, :cond_6

    .line 86
    const-string p0, "Reject"

    .line 88
    return-object p0

    .line 89
    :cond_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    invoke-virtual {v1}, Lq0/d;->h()I

    .line 95
    move-result v2

    .line 96
    if-ne p0, v2, :cond_7

    .line 98
    const-string p0, "SegmentFrequentTick"

    .line 100
    return-object p0

    .line 101
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    invoke-virtual {v1}, Lq0/d;->i()I

    .line 107
    move-result v2

    .line 108
    if-ne p0, v2, :cond_8

    .line 110
    const-string p0, "SegmentTick"

    .line 112
    return-object p0

    .line 113
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 116
    invoke-virtual {v1}, Lq0/d;->j()I

    .line 119
    move-result v2

    .line 120
    if-ne p0, v2, :cond_9

    .line 122
    const-string p0, "TextHandleMove"

    .line 124
    return-object p0

    .line 125
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    invoke-virtual {v1}, Lq0/d;->k()I

    .line 131
    move-result v2

    .line 132
    if-ne p0, v2, :cond_a

    .line 134
    const-string p0, "ToggleOff"

    .line 136
    return-object p0

    .line 137
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    invoke-virtual {v1}, Lq0/d;->l()I

    .line 143
    move-result v2

    .line 144
    if-ne p0, v2, :cond_b

    .line 146
    const-string p0, "ToggleOn"

    .line 148
    return-object p0

    .line 149
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 152
    invoke-virtual {v1}, Lq0/d;->m()I

    .line 155
    move-result v0

    .line 156
    if-ne p0, v0, :cond_c

    .line 158
    const-string p0, "VirtualKey"

    .line 160
    return-object p0

    .line 161
    :cond_c
    const-string p0, "Invalid"

    .line 163
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lq0/b;->a:I

    .line 3
    invoke-static {v0, p1}, Lq0/b;->c(ILjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final synthetic g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lq0/b;->a:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lq0/b;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lq0/b;->a:I

    .line 3
    invoke-static {v0}, Lq0/b;->f(I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
