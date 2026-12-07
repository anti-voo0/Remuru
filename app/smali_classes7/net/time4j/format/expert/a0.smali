.class public final enum Lnet/time4j/format/expert/a0;
.super Ljava/lang/Enum;
.source "PatternType.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lnet/time4j/format/expert/a0;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lnet/time4j/format/expert/a0;

.field public static final enum CLDR:Lnet/time4j/format/expert/a0;

.field public static final enum CLDR_24:Lnet/time4j/format/expert/a0;

.field public static final enum CLDR_DATE:Lnet/time4j/format/expert/a0;

.field public static final enum DYNAMIC:Lnet/time4j/format/expert/a0;

.field public static final enum SIMPLE_DATE_FORMAT:Lnet/time4j/format/expert/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/a0;

    .line 3
    const-string v1, "CLDR"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lnet/time4j/format/expert/a0;->CLDR:Lnet/time4j/format/expert/a0;

    .line 11
    new-instance v1, Lnet/time4j/format/expert/a0;

    .line 13
    const-string v2, "SIMPLE_DATE_FORMAT"

    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v1, Lnet/time4j/format/expert/a0;->SIMPLE_DATE_FORMAT:Lnet/time4j/format/expert/a0;

    .line 21
    new-instance v2, Lnet/time4j/format/expert/a0;

    .line 23
    const-string v3, "CLDR_24"

    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v2, Lnet/time4j/format/expert/a0;->CLDR_24:Lnet/time4j/format/expert/a0;

    .line 31
    new-instance v3, Lnet/time4j/format/expert/a0;

    .line 33
    const-string v4, "CLDR_DATE"

    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v3, Lnet/time4j/format/expert/a0;->CLDR_DATE:Lnet/time4j/format/expert/a0;

    .line 41
    new-instance v4, Lnet/time4j/format/expert/a0;

    .line 43
    const-string v5, "DYNAMIC"

    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 49
    sput-object v4, Lnet/time4j/format/expert/a0;->DYNAMIC:Lnet/time4j/format/expert/a0;

    .line 51
    filled-new-array {v0, v1, v2, v3, v4}, [Lnet/time4j/format/expert/a0;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lnet/time4j/format/expert/a0;->$VALUES:[Lnet/time4j/format/expert/a0;

    .line 57
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method private static a(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/q;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "+",
            "Ljava/lang/Enum;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Lnet/time4j/format/expert/c$d;->C(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 6
    return-void
.end method

.method private static b(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "+",
            "Ljava/lang/Enum;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 4
    return-void
.end method

.method private static c(Lnet/time4j/format/expert/c$d;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p1, v0, :cond_4

    .line 5
    if-eq p1, v1, :cond_3

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_2

    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/4 v0, 0x5

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 18
    sget-object v0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 20
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 23
    sget-object p1, Lnet/time4j/l0;->t:Lnet/time4j/f0;

    .line 25
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 28
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 34
    const-string v0, "Too many pattern letters for month: "

    .line 36
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p0

    .line 44
    :cond_1
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 46
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 48
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 51
    sget-object p1, Lnet/time4j/l0;->t:Lnet/time4j/f0;

    .line 53
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 56
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 59
    return-void

    .line 60
    :cond_2
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 62
    sget-object v0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 64
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 67
    sget-object p1, Lnet/time4j/l0;->t:Lnet/time4j/f0;

    .line 69
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 72
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 75
    return-void

    .line 76
    :cond_3
    sget-object p1, Lnet/time4j/l0;->u:Lnet/time4j/q0;

    .line 78
    invoke-virtual {p0, p1, v1}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 81
    return-void

    .line 82
    :cond_4
    sget-object p1, Lnet/time4j/l0;->u:Lnet/time4j/q0;

    .line 84
    invoke-virtual {p0, p1, v0, v1}, Lnet/time4j/format/expert/c$d;->p(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 87
    return-void
.end method

.method private static d(Lnet/time4j/format/expert/c$d;ILnet/time4j/format/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Enum<",
            "TV;>;>(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;I",
            "Lnet/time4j/format/v<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p1, v0, :cond_3

    .line 5
    if-eq p1, v1, :cond_3

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_2

    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/4 v0, 0x5

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 18
    sget-object v0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 20
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 23
    invoke-virtual {p0, p2}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 26
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 29
    return-void

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 32
    const-string p2, "Too many pattern letters for month: "

    .line 34
    invoke-static {p2, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p0

    .line 42
    :cond_1
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 44
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 46
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 49
    invoke-virtual {p0, p2}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 52
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 55
    return-void

    .line 56
    :cond_2
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 58
    sget-object v0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 60
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 63
    invoke-virtual {p0, p2}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 66
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 69
    return-void

    .line 70
    :cond_3
    invoke-interface {p2}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 73
    move-result-object v2

    .line 74
    const-class v3, Ljava/lang/Enum;

    .line 76
    invoke-virtual {v3, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_6

    .line 82
    if-ne p1, v0, :cond_4

    .line 84
    invoke-virtual {p0, p2, v0, v1}, Lnet/time4j/format/expert/c$d;->C(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 87
    return-void

    .line 88
    :cond_4
    if-ne p1, v1, :cond_5

    .line 90
    invoke-virtual {p0, p2, v1}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 93
    :cond_5
    return-void

    .line 94
    :cond_6
    sget-object v0, Lec/a;->W1:Lnet/time4j/engine/c;

    .line 96
    invoke-virtual {p0, v0, p1}, Lnet/time4j/format/expert/c$d;->t0(Lnet/time4j/engine/c;I)Lnet/time4j/format/expert/c$d;

    .line 99
    invoke-virtual {p0, p2}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 102
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 105
    return-void
.end method

.method private static e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;C",
            "Lnet/time4j/format/expert/c$d<",
            "*>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne p3, v1, :cond_0

    .line 5
    invoke-virtual {p2, p0, v1, v0}, Lnet/time4j/format/expert/c$d;->p(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 8
    return-void

    .line 9
    :cond_0
    if-eq p3, v0, :cond_2

    .line 11
    if-eqz p4, :cond_1

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 18
    const-string p4, "Too many pattern letters ("

    .line 20
    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    const-string p1, "): "

    .line 28
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p1

    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p0

    .line 42
    :cond_2
    :goto_0
    invoke-virtual {p2, p0, p3}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 45
    return-void
.end method

.method private static f(Lnet/time4j/format/expert/c$d;CIZ)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;CIZ)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "Z"

    .line 5
    if-eq p2, v1, :cond_8

    .line 7
    const/4 v3, 0x2

    .line 8
    const-string v4, "+0000"

    .line 10
    if-eq p2, v3, :cond_6

    .line 12
    const/4 v3, 0x3

    .line 13
    const-string v5, "+00:00"

    .line 15
    if-eq p2, v3, :cond_4

    .line 17
    const/4 v3, 0x4

    .line 18
    if-eq p2, v3, :cond_2

    .line 20
    const/4 v0, 0x5

    .line 21
    if-ne p2, v0, :cond_1

    .line 23
    sget-object p1, Lnet/time4j/format/e;->LONG:Lnet/time4j/format/e;

    .line 25
    if-eqz p3, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v2, v5

    .line 29
    :goto_0
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p0, p1, v1, p2}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    .line 36
    return-void

    .line 37
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 39
    new-instance p3, Ljava/lang/StringBuilder;

    .line 41
    const-string v0, "Too many pattern letters ("

    .line 43
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    const-string p1, "): "

    .line 51
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object p1

    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    throw p0

    .line 65
    :cond_2
    sget-object p1, Lnet/time4j/format/e;->LONG:Lnet/time4j/format/e;

    .line 67
    if-eqz p3, :cond_3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-object v2, v4

    .line 71
    :goto_1
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p0, p1, v0, p2}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    .line 78
    return-void

    .line 79
    :cond_4
    sget-object p1, Lnet/time4j/format/e;->MEDIUM:Lnet/time4j/format/e;

    .line 81
    if-eqz p3, :cond_5

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    move-object v2, v5

    .line 85
    :goto_2
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 88
    move-result-object p2

    .line 89
    invoke-virtual {p0, p1, v1, p2}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    .line 92
    return-void

    .line 93
    :cond_6
    sget-object p1, Lnet/time4j/format/e;->MEDIUM:Lnet/time4j/format/e;

    .line 95
    if-eqz p3, :cond_7

    .line 97
    goto :goto_3

    .line 98
    :cond_7
    move-object v2, v4

    .line 99
    :goto_3
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p0, p1, v0, p2}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    .line 106
    return-void

    .line 107
    :cond_8
    sget-object p1, Lnet/time4j/format/e;->SHORT:Lnet/time4j/format/e;

    .line 109
    if-eqz p3, :cond_9

    .line 111
    goto :goto_4

    .line 112
    :cond_9
    const-string v2, "+00"

    .line 114
    :goto_4
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 117
    move-result-object p2

    .line 118
    invoke-virtual {p0, p1, v0, p2}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    .line 121
    return-void
.end method

.method private static g(Lnet/time4j/format/expert/c$d;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_3

    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_3

    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_2

    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/4 v0, 0x5

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 18
    sget-object v0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 20
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 23
    sget-object p1, Lnet/time4j/l0;->s:Lnet/time4j/f0;

    .line 25
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 28
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 31
    return-void

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 34
    const-string v0, "Too many pattern letters for quarter-of-year: "

    .line 36
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p0

    .line 44
    :cond_1
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 46
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 48
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 51
    sget-object p1, Lnet/time4j/l0;->s:Lnet/time4j/f0;

    .line 53
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 56
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 59
    return-void

    .line 60
    :cond_2
    sget-object p1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 62
    sget-object v0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 64
    invoke-virtual {p0, p1, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 67
    sget-object p1, Lnet/time4j/l0;->s:Lnet/time4j/f0;

    .line 69
    invoke-virtual {p0, p1}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 72
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 75
    return-void

    .line 76
    :cond_3
    sget-object v0, Lnet/time4j/l0;->s:Lnet/time4j/f0;

    .line 78
    invoke-virtual {p0, v0, p1}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 81
    return-void
.end method

.method private static h(I)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x41

    .line 3
    if-lt p0, v0, :cond_0

    .line 5
    const/16 v0, 0x5a

    .line 7
    if-gt p0, v0, :cond_0

    .line 9
    return p0

    .line 10
    :cond_0
    add-int/lit8 p0, p0, -0x20

    .line 12
    return p0
.end method

.method private static i(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method private j(Lnet/time4j/format/expert/c$d;Ljava/util/Locale;CI)Ljava/util/Map;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Ljava/util/Locale;",
            "CI)",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/format/expert/a0;->t(Lnet/time4j/format/expert/c$d;)Lnet/time4j/engine/x;

    .line 4
    move-result-object v2

    .line 5
    invoke-static {p3}, Lnet/time4j/format/expert/a0;->w(C)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {v2}, Lnet/time4j/format/expert/a0;->x(Lnet/time4j/engine/x;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    move-object v5, p2

    .line 20
    move v3, p3

    .line 21
    move v4, p4

    .line 22
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/a0;->r(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;CILjava/util/Locale;)Ljava/util/Map;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    move-object v1, p1

    .line 28
    move-object v3, p2

    .line 29
    move v4, p3

    .line 30
    move v5, p4

    .line 31
    const/16 p1, 0x68

    .line 33
    if-ne v4, p1, :cond_2

    .line 35
    invoke-static {v2}, Lnet/time4j/format/expert/a0;->s(Lnet/time4j/engine/x;)Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    const-string p2, "ethiopic"

    .line 41
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 47
    invoke-static {v2}, Lnet/time4j/format/expert/a0;->q(Lnet/time4j/engine/x;)Lnet/time4j/engine/q;

    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_1

    .line 53
    const/4 p2, 0x0

    .line 54
    invoke-static {p1, v4, v1, v5, p2}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    .line 57
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 59
    return-object p1

    .line 60
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 62
    const-string p2, "Ethiopian time not available."

    .line 64
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 67
    throw p1

    .line 68
    :cond_2
    const/4 v6, 0x0

    .line 69
    move-object v0, p0

    .line 70
    invoke-direct/range {v0 .. v6}, Lnet/time4j/format/expert/a0;->l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;

    .line 73
    move-result-object p1

    .line 74
    return-object p1
.end method

.method private k(Lnet/time4j/format/expert/c$d;Ljava/util/Locale;CI)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Ljava/util/Locale;",
            "CI)",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x48

    .line 3
    if-ne p3, v0, :cond_0

    .line 5
    sget-object p2, Lnet/time4j/m0;->y:Lnet/time4j/q0;

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {p2, p3, p1, p4, v0}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    .line 11
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lnet/time4j/format/expert/a0;->j(Lnet/time4j/format/expert/c$d;Ljava/util/Locale;CI)Ljava/util/Map;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method private l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Lnet/time4j/engine/x<",
            "*>;",
            "Ljava/util/Locale;",
            "CIZ)",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Too many pattern letters (z): "

    const/4 v1, 0x5

    const/4 v2, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x4

    const/4 v8, 0x1

    packed-switch p4, :pswitch_data_0

    .line 2
    :pswitch_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Unsupported pattern symbol: "

    .line 3
    invoke-static {p2, p4}, Landroidx/compose/runtime/tooling/f0;->a(Ljava/lang/String;C)Ljava/lang/String;

    move-result-object p2

    .line 4
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1
    if-ge p5, v5, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->I()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    if-eq p5, v5, :cond_2

    if-eqz p6, :cond_1

    goto :goto_0

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->y()Lnet/time4j/format/expert/c$d;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_c

    .line 8
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_2
    if-ne p5, v4, :cond_3

    .line 9
    sget-object p2, Lnet/time4j/l0;->q:Lnet/time4j/c;

    invoke-virtual {p1, p2}, Lnet/time4j/format/expert/c$d;->S(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 10
    :cond_3
    sget-object p2, Lnet/time4j/l0;->q:Lnet/time4j/c;

    invoke-virtual {p1, p2, p5, v3}, Lnet/time4j/format/expert/c$d;->T(Lnet/time4j/engine/q;IZ)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 11
    :pswitch_3
    invoke-static {p1, p4, p5, v3}, Lnet/time4j/format/expert/a0;->f(Lnet/time4j/format/expert/c$d;CIZ)V

    goto/16 :goto_c

    :pswitch_4
    if-gt p5, v4, :cond_6

    .line 12
    invoke-static {p3}, Lnet/time4j/i1;->k(Ljava/util/Locale;)Lnet/time4j/i1;

    move-result-object p3

    invoke-virtual {p3}, Lnet/time4j/i1;->p()Lnet/time4j/c;

    move-result-object p3

    .line 13
    invoke-virtual {p2}, Lnet/time4j/engine/x;->N()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lnet/time4j/engine/q;

    .line 14
    invoke-interface {v0}, Lnet/time4j/engine/q;->l()C

    move-result v1

    if-ne v1, p4, :cond_4

    sget-object v1, Lnet/time4j/i1;->q:Lnet/time4j/i1;

    .line 15
    invoke-virtual {v1}, Lnet/time4j/i1;->p()Lnet/time4j/c;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 16
    invoke-virtual {v1}, Lnet/time4j/i1;->p()Lnet/time4j/c;

    move-result-object p3

    .line 17
    :cond_5
    invoke-static {p3, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    .line 18
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (w): "

    .line 19
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 20
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 21
    :pswitch_5
    sget-object p2, Lnet/time4j/l0;->q:Lnet/time4j/c;

    invoke-virtual {p1, p2, p5, v8}, Lnet/time4j/format/expert/c$d;->T(Lnet/time4j/engine/q;IZ)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 22
    :pswitch_6
    sget-object p2, Lnet/time4j/m0;->B:Lnet/time4j/q0;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    .line 23
    :pswitch_7
    sget-object p2, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    sget-object p3, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 24
    sget-object p2, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    const/16 p3, 0x30

    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->s0(Lnet/time4j/engine/c;C)Lnet/time4j/format/expert/c$d;

    .line 25
    sget-object p2, Lnet/time4j/l0;->q:Lnet/time4j/c;

    invoke-virtual {p1, p2, p5, v8}, Lnet/time4j/format/expert/c$d;->T(Lnet/time4j/engine/q;IZ)Lnet/time4j/format/expert/c$d;

    .line 26
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 27
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 28
    :pswitch_8
    sget-object p2, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    sget-object p3, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 29
    invoke-static {p1, p5}, Lnet/time4j/format/expert/a0;->g(Lnet/time4j/format/expert/c$d;I)V

    .line 30
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 31
    :pswitch_9
    sget-object p2, Lnet/time4j/m0;->z:Lnet/time4j/q0;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    .line 32
    :pswitch_a
    sget-object p2, Lnet/time4j/m0;->v:Lnet/time4j/c;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    .line 33
    :pswitch_b
    sget-object p2, Lnet/time4j/m0;->u:Lnet/time4j/c;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    .line 34
    :pswitch_c
    sget-object p2, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    const/16 p3, 0x12

    sget-object p4, Lnet/time4j/format/expert/b0;->SHOW_WHEN_NEGATIVE:Lnet/time4j/format/expert/b0;

    invoke-virtual {p1, p2, p5, p3, p4}, Lnet/time4j/format/expert/c$d;->x(Lnet/time4j/engine/q;IILnet/time4j/format/expert/b0;)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :pswitch_d
    if-gt p5, v4, :cond_7

    .line 35
    invoke-static {p3}, Lnet/time4j/i1;->k(Ljava/util/Locale;)Lnet/time4j/i1;

    move-result-object p2

    invoke-virtual {p2}, Lnet/time4j/i1;->j()Lnet/time4j/f0;

    move-result-object p2

    .line 36
    invoke-virtual {p1, p2, p5}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :cond_7
    const/16 v5, 0x45

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v6, p5

    move v7, p6

    .line 37
    invoke-direct/range {v1 .. v7}, Lnet/time4j/format/expert/a0;->l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;

    goto/16 :goto_c

    .line 38
    :pswitch_e
    sget-object p2, Lnet/time4j/l0;->v:Lnet/time4j/q0;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    :pswitch_f
    if-eq p5, v4, :cond_9

    .line 39
    sget-object p4, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    sget-object v0, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    invoke-virtual {p1, p4, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    if-ne p5, v8, :cond_8

    .line 40
    invoke-static {p3}, Lnet/time4j/i1;->k(Ljava/util/Locale;)Lnet/time4j/i1;

    move-result-object p2

    invoke-virtual {p2}, Lnet/time4j/i1;->j()Lnet/time4j/f0;

    move-result-object p2

    .line 41
    invoke-virtual {p1, p2, v8}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    goto :goto_2

    :cond_8
    const/16 v5, 0x45

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v6, p5

    move v7, p6

    .line 42
    invoke-direct/range {v1 .. v7}, Lnet/time4j/format/expert/a0;->l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;

    .line 43
    :goto_2
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 44
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Invalid pattern count of 2 for symbol \'c\'."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 45
    :pswitch_10
    invoke-static {p5}, Lnet/time4j/format/expert/a0;->v(I)Lnet/time4j/format/x;

    move-result-object p2

    .line 46
    sget-object p3, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    invoke-virtual {p1, p3, p2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 47
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->h()Lnet/time4j/format/expert/c$d;

    .line 48
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :pswitch_11
    if-eqz p6, :cond_a

    .line 49
    sget-object p3, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    goto :goto_3

    :cond_a
    invoke-static {p5}, Lnet/time4j/format/expert/a0;->v(I)Lnet/time4j/format/x;

    move-result-object p3

    .line 50
    :goto_3
    sget-object p4, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    invoke-virtual {p1, p4, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 51
    sget-object p3, Lnet/time4j/m0;->t:Lnet/time4j/m1;

    invoke-virtual {p1, p3}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 52
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 53
    invoke-static {p2}, Lnet/time4j/format/expert/a0;->s(Lnet/time4j/engine/x;)Ljava/lang/String;

    move-result-object p1

    const-string p3, "ethiopic"

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_24

    .line 54
    invoke-static {p2}, Lnet/time4j/format/expert/a0;->q(Lnet/time4j/engine/x;)Lnet/time4j/engine/q;

    move-result-object p1

    if-eqz p1, :cond_b

    .line 55
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 56
    sget-object p3, Lnet/time4j/m0;->u:Lnet/time4j/c;

    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2

    .line 57
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Ethiopian time not available."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_12
    if-ge p5, v5, :cond_c

    .line 58
    sget-object p2, Lnet/time4j/format/e;->LONG:Lnet/time4j/format/e;

    const-string p3, "+0000"

    .line 59
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    .line 60
    invoke-virtual {p1, p2, v3, p3}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :cond_c
    if-ne p5, v5, :cond_d

    .line 61
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->w()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :cond_d
    if-ne p5, v1, :cond_e

    .line 62
    sget-object p2, Lnet/time4j/format/e;->LONG:Lnet/time4j/format/e;

    const-string p3, "Z"

    .line 63
    invoke-static {p3}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    .line 64
    invoke-virtual {p1, p2, v8, p3}, Lnet/time4j/format/expert/c$d;->R(Lnet/time4j/format/e;ZLjava/util/List;)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 65
    :cond_e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (Z): "

    .line 66
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 67
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_13
    if-ne p5, v4, :cond_f

    .line 68
    sget-object p2, Lnet/time4j/l0;->r:Lnet/time4j/c;

    invoke-virtual {p1, p2}, Lnet/time4j/format/expert/c$d;->S(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 69
    :cond_f
    sget-object p2, Lnet/time4j/l0;->r:Lnet/time4j/c;

    invoke-virtual {p1, p2, p5, v3}, Lnet/time4j/format/expert/c$d;->T(Lnet/time4j/engine/q;IZ)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 70
    :pswitch_14
    invoke-static {p1, p4, p5, v8}, Lnet/time4j/format/expert/a0;->f(Lnet/time4j/format/expert/c$d;CIZ)V

    goto/16 :goto_c

    :pswitch_15
    if-ne p5, v8, :cond_10

    .line 71
    invoke-static {p3}, Lnet/time4j/i1;->k(Ljava/util/Locale;)Lnet/time4j/i1;

    move-result-object p2

    invoke-virtual {p2}, Lnet/time4j/i1;->o()Lnet/time4j/c;

    move-result-object p2

    invoke-virtual {p1, p2, v8}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 72
    :cond_10
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (W): "

    .line 73
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 74
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_16
    if-ne p5, v4, :cond_11

    .line 75
    :try_start_1
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->N()Lnet/time4j/format/expert/c$d;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_c

    :catch_1
    move-exception v0

    move-object p1, v0

    .line 76
    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 77
    :cond_11
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Count of pattern letters is not 2: "

    .line 78
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 79
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 80
    :pswitch_17
    sget-object p2, Lnet/time4j/m0;->F:Lnet/time4j/q0;

    invoke-virtual {p1, p2, p5, p5, v3}, Lnet/time4j/format/expert/c$d;->n(Lnet/time4j/engine/q;IIZ)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 81
    :pswitch_18
    invoke-static {p1, p5}, Lnet/time4j/format/expert/a0;->g(Lnet/time4j/format/expert/c$d;I)V

    goto/16 :goto_c

    :pswitch_19
    if-ne p5, v8, :cond_12

    .line 82
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->H()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :cond_12
    if-ne p5, v5, :cond_13

    .line 83
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->w()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 84
    :cond_13
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Count of pattern letters is not 1 or 4: "

    .line 85
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 86
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_1a
    if-eqz p6, :cond_14

    goto :goto_4

    :cond_14
    move v5, p5

    .line 87
    :goto_4
    invoke-static {p5, v5}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {p1, p2}, Lnet/time4j/format/expert/a0;->c(Lnet/time4j/format/expert/c$d;I)V

    goto/16 :goto_c

    .line 88
    :pswitch_1b
    sget-object p2, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    sget-object p3, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    if-eqz p6, :cond_15

    goto :goto_5

    :cond_15
    move v5, p5

    .line 89
    :goto_5
    invoke-static {p5, v5}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {p1, p2}, Lnet/time4j/format/expert/a0;->c(Lnet/time4j/format/expert/c$d;I)V

    .line 90
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    .line 91
    :pswitch_1c
    sget-object p2, Lnet/time4j/m0;->w:Lnet/time4j/q0;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    .line 92
    :pswitch_1d
    sget-object p2, Lnet/time4j/m0;->x:Lnet/time4j/q0;

    invoke-static {p2, p4, p1, p5, p6}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    goto/16 :goto_c

    :pswitch_1e
    if-gt p5, v2, :cond_16

    .line 93
    sget-object p2, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    goto :goto_7

    :cond_16
    if-eq p5, v5, :cond_19

    if-eqz p6, :cond_17

    goto :goto_6

    :cond_17
    if-ne p5, v1, :cond_18

    .line 94
    sget-object p2, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    goto :goto_7

    .line 95
    :cond_18
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (G): "

    .line 96
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 97
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 98
    :cond_19
    :goto_6
    sget-object p2, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 99
    :goto_7
    sget-object p4, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    invoke-virtual {p1, p4, p2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 100
    invoke-static {p3}, Lnet/time4j/history/d;->D(Ljava/util/Locale;)Lnet/time4j/history/d;

    move-result-object p2

    .line 101
    invoke-virtual {p2}, Lnet/time4j/history/d;->i()Lnet/time4j/engine/q;

    move-result-object p3

    const-class p4, Lnet/time4j/format/v;

    invoke-virtual {p4, p3}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lnet/time4j/format/v;

    .line 102
    invoke-virtual {p1, p3}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 103
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 104
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 105
    sget-object p3, Lnet/time4j/l0;->q:Lnet/time4j/c;

    invoke-virtual {p2}, Lnet/time4j/history/d;->M()Lnet/time4j/format/v;

    move-result-object p4

    invoke-virtual {p1, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    sget-object p3, Lnet/time4j/l0;->t:Lnet/time4j/f0;

    invoke-virtual {p2}, Lnet/time4j/history/d;->C()Lnet/time4j/format/v;

    move-result-object p4

    invoke-virtual {p1, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    sget-object p3, Lnet/time4j/l0;->u:Lnet/time4j/q0;

    invoke-virtual {p2}, Lnet/time4j/history/d;->C()Lnet/time4j/format/v;

    move-result-object p4

    invoke-virtual {p1, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    sget-object p3, Lnet/time4j/l0;->v:Lnet/time4j/q0;

    invoke-virtual {p2}, Lnet/time4j/history/d;->g()Lnet/time4j/engine/q;

    move-result-object p4

    invoke-virtual {p1, p3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    sget-object p3, Lnet/time4j/l0;->x:Lnet/time4j/q0;

    invoke-virtual {p2}, Lnet/time4j/history/d;->h()Lnet/time4j/engine/q;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1

    :pswitch_1f
    if-eq p5, v8, :cond_1b

    if-eqz p6, :cond_1a

    goto :goto_8

    .line 110
    :cond_1a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (F): "

    .line 111
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 112
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 113
    :cond_1b
    :goto_8
    sget-object p2, Lnet/time4j/l0;->z:Lnet/time4j/j0;

    invoke-virtual {p1, p2, p5}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    goto/16 :goto_c

    :pswitch_20
    if-gt p5, v2, :cond_1c

    .line 114
    sget-object p2, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    goto :goto_a

    :cond_1c
    if-eq p5, v5, :cond_20

    if-eqz p6, :cond_1d

    goto :goto_9

    :cond_1d
    if-ne p5, v1, :cond_1e

    .line 115
    sget-object p2, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    goto :goto_a

    :cond_1e
    const/4 p2, 0x6

    if-ne p5, p2, :cond_1f

    .line 116
    sget-object p2, Lnet/time4j/format/x;->SHORT:Lnet/time4j/format/x;

    goto :goto_a

    .line 117
    :cond_1f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (E): "

    .line 118
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 119
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 120
    :cond_20
    :goto_9
    sget-object p2, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 121
    :goto_a
    sget-object p3, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    invoke-virtual {p1, p3, p2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 122
    sget-object p2, Lnet/time4j/l0;->w:Lnet/time4j/f0;

    invoke-virtual {p1, p2}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 123
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto :goto_c

    :pswitch_21
    if-ge p5, v2, :cond_21

    .line 124
    sget-object p2, Lnet/time4j/l0;->x:Lnet/time4j/q0;

    invoke-virtual {p1, p2, p5, v2}, Lnet/time4j/format/expert/c$d;->p(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    goto :goto_c

    :cond_21
    if-eq p5, v2, :cond_23

    if-eqz p6, :cond_22

    goto :goto_b

    .line 125
    :cond_22
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Too many pattern letters (D): "

    .line 126
    invoke-static {p2, p5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p2

    .line 127
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 128
    :cond_23
    :goto_b
    sget-object p2, Lnet/time4j/l0;->x:Lnet/time4j/q0;

    invoke-virtual {p1, p2, p5}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    goto :goto_c

    .line 129
    :pswitch_22
    invoke-static {p5}, Lnet/time4j/format/expert/a0;->v(I)Lnet/time4j/format/x;

    move-result-object p2

    .line 130
    sget-object p3, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    invoke-virtual {p1, p3, p2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 131
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->g()Lnet/time4j/format/expert/c$d;

    .line 132
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    goto :goto_c

    .line 133
    :pswitch_23
    sget-object p2, Lnet/time4j/m0;->G:Lnet/time4j/q0;

    const/16 p3, 0x8

    invoke-virtual {p1, p2, p5, p3}, Lnet/time4j/format/expert/c$d;->p(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 134
    :cond_24
    :goto_c
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    return-object p1

    .line 1
    :pswitch_data_0
    .packed-switch 0x41
        :pswitch_23
        :pswitch_22
        :pswitch_0
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_0
        :pswitch_0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_0
        :pswitch_19
        :pswitch_0
        :pswitch_18
        :pswitch_0
        :pswitch_17
        :pswitch_0
        :pswitch_0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_0
        :pswitch_c
        :pswitch_b
        :pswitch_0
        :pswitch_0
        :pswitch_a
        :pswitch_0
        :pswitch_9
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private m(Lnet/time4j/format/expert/c$d;CILjava/util/Locale;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;CI",
            "Ljava/util/Locale;",
            ")",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x41

    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt p2, v0, :cond_0

    .line 6
    const/16 v0, 0x5a

    .line 8
    if-gt p2, v0, :cond_0

    .line 10
    move v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {p1}, Lnet/time4j/format/expert/a0;->t(Lnet/time4j/format/expert/c$d;)Lnet/time4j/engine/x;

    .line 16
    move-result-object v2

    .line 17
    invoke-static {v2, p4, p2}, Lnet/time4j/format/expert/a0;->o(Lnet/time4j/engine/x;Ljava/util/Locale;I)Lnet/time4j/engine/q;

    .line 20
    move-result-object p4

    .line 21
    if-eqz p4, :cond_a

    .line 23
    const-class v2, Ljava/lang/Enum;

    .line 25
    if-eqz v0, :cond_7

    .line 27
    instance-of v0, p4, Lnet/time4j/format/v;

    .line 29
    if-nez v0, :cond_1

    .line 31
    invoke-interface {p4}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v2, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_7

    .line 41
    :cond_1
    if-eq p3, v1, :cond_5

    .line 43
    const/4 v1, 0x2

    .line 44
    if-eq p3, v1, :cond_4

    .line 46
    const/4 v1, 0x3

    .line 47
    if-eq p3, v1, :cond_3

    .line 49
    const/4 v1, 0x4

    .line 50
    if-ne p3, v1, :cond_2

    .line 52
    sget-object p2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 54
    sget-object p3, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 56
    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 62
    const-string p3, "Illegal count of symbols: "

    .line 64
    invoke-static {p3, p2}, Landroidx/compose/runtime/tooling/f0;->a(Ljava/lang/String;C)Ljava/lang/String;

    .line 67
    move-result-object p2

    .line 68
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p1

    .line 72
    :cond_3
    sget-object p2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 74
    sget-object p3, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 76
    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    sget-object p2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 82
    sget-object p3, Lnet/time4j/format/x;->SHORT:Lnet/time4j/format/x;

    .line 84
    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    sget-object p2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 90
    sget-object p3, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 92
    invoke-virtual {p1, p2, p3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 95
    :goto_1
    if-eqz v0, :cond_6

    .line 97
    check-cast p4, Lnet/time4j/format/v;

    .line 99
    invoke-virtual {p1, p4}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    invoke-virtual {p1, p4}, Lnet/time4j/format/expert/c$d;->K(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 106
    :goto_2
    invoke-virtual {p1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 109
    goto :goto_3

    .line 110
    :cond_7
    invoke-interface {p4}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 113
    move-result-object p2

    .line 114
    const-class v0, Ljava/lang/Integer;

    .line 116
    const/16 v1, 0x9

    .line 118
    if-ne p2, v0, :cond_8

    .line 120
    invoke-virtual {p1, p4, p3, v1}, Lnet/time4j/format/expert/c$d;->p(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 123
    goto :goto_3

    .line 124
    :cond_8
    invoke-interface {p4}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 127
    move-result-object p2

    .line 128
    invoke-virtual {v2, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 131
    move-result p2

    .line 132
    if-eqz p2, :cond_9

    .line 134
    invoke-virtual {p1, p4, p3, v1}, Lnet/time4j/format/expert/c$d;->C(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 137
    :goto_3
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 139
    return-object p1

    .line 140
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 142
    new-instance p2, Ljava/lang/StringBuilder;

    .line 144
    const-string p3, "Can only handle enum or integer elements in a numerical way: "

    .line 146
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 149
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 152
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    move-result-object p2

    .line 156
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 159
    throw p1

    .line 160
    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 162
    const-string p3, "Cannot resolve symbol: "

    .line 164
    invoke-static {p3, p2}, Landroidx/compose/runtime/tooling/f0;->a(Ljava/lang/String;C)Ljava/lang/String;

    .line 167
    move-result-object p2

    .line 168
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 171
    throw p1
.end method

.method private static n(Ljava/util/Set;CLjava/lang/String;)Lnet/time4j/engine/q;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lnet/time4j/engine/q<",
            "*>;>;C",
            "Ljava/lang/String;",
            ")",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x4c

    .line 3
    const/16 v1, 0x4d

    .line 5
    if-ne p1, v0, :cond_0

    .line 7
    move v0, v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0x63

    .line 11
    if-ne p1, v0, :cond_1

    .line 13
    const/16 v0, 0x65

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v0, p1

    .line 17
    :goto_0
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    move-result-object p0

    .line 21
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_4

    .line 27
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lnet/time4j/engine/q;

    .line 33
    invoke-interface {v2}, Lnet/time4j/engine/q;->s0()Z

    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_2

    .line 39
    invoke-interface {v2}, Lnet/time4j/engine/q;->l()C

    .line 42
    move-result v3

    .line 43
    if-ne v3, v0, :cond_2

    .line 45
    if-ne v0, v1, :cond_3

    .line 47
    invoke-interface {v2}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 50
    move-result-object v3

    .line 51
    const-string v4, "MONTH_AS_NUMBER"

    .line 53
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_2

    .line 59
    :cond_3
    return-object v2

    .line 60
    :cond_4
    const/16 p0, 0x79

    .line 62
    if-ne p1, p0, :cond_5

    .line 64
    const-string p0, "net.time4j.PlainDate"

    .line 66
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_5

    .line 72
    sget-object p0, Lnet/time4j/l0;->q:Lnet/time4j/c;

    .line 74
    return-object p0

    .line 75
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 77
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    const-string v1, "Cannot find any chronological date element for symbol "

    .line 81
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 84
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 87
    const-string p1, " in \""

    .line 89
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    const-string p1, "\"."

    .line 97
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    move-result-object p1

    .line 104
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 107
    throw p0
.end method

.method private static o(Lnet/time4j/engine/x;Ljava/util/Locale;I)Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/x<",
            "*>;",
            "Ljava/util/Locale;",
            "I)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lnet/time4j/format/expert/a0;->p(Lnet/time4j/engine/x;Ljava/util/Locale;IZ)Lnet/time4j/engine/q;

    .line 5
    move-result-object v0

    .line 6
    if-nez v0, :cond_0

    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-static {p0, p1, p2, v0}, Lnet/time4j/format/expert/a0;->p(Lnet/time4j/engine/x;Ljava/util/Locale;IZ)Lnet/time4j/engine/q;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    return-object v0
.end method

.method private static p(Lnet/time4j/engine/x;Ljava/util/Locale;IZ)Lnet/time4j/engine/q;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/x<",
            "*>;",
            "Ljava/util/Locale;",
            "IZ)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-static {p2}, Lnet/time4j/format/expert/a0;->h(I)I

    .line 6
    move-result p2

    .line 7
    :cond_0
    invoke-virtual {p0}, Lnet/time4j/engine/x;->N()Ljava/util/Set;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v0

    .line 15
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lnet/time4j/engine/q;

    .line 27
    invoke-interface {v1}, Lnet/time4j/engine/q;->l()C

    .line 30
    move-result v2

    .line 31
    if-eqz p3, :cond_2

    .line 33
    invoke-static {v2}, Lnet/time4j/format/expert/a0;->h(I)I

    .line 36
    move-result v2

    .line 37
    :cond_2
    if-ne v2, p2, :cond_1

    .line 39
    return-object v1

    .line 40
    :cond_3
    invoke-virtual {p0}, Lnet/time4j/engine/x;->K()Ljava/util/List;

    .line 43
    move-result-object p0

    .line 44
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    move-result-object p0

    .line 48
    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_7

    .line 54
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lnet/time4j/engine/s;

    .line 60
    invoke-static {}, Lnet/time4j/format/a;->f()Lnet/time4j/format/a;

    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v0, p1, v1}, Lnet/time4j/engine/s;->b(Ljava/util/Locale;Lnet/time4j/engine/d;)Ljava/util/Set;

    .line 67
    move-result-object v0

    .line 68
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 71
    move-result-object v0

    .line 72
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_4

    .line 78
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lnet/time4j/engine/q;

    .line 84
    invoke-interface {v1}, Lnet/time4j/engine/q;->l()C

    .line 87
    move-result v2

    .line 88
    if-eqz p3, :cond_6

    .line 90
    invoke-static {v2}, Lnet/time4j/format/expert/a0;->h(I)I

    .line 93
    move-result v2

    .line 94
    :cond_6
    if-ne v2, p2, :cond_5

    .line 96
    return-object v1

    .line 97
    :cond_7
    const/4 p0, 0x0

    .line 98
    return-object p0
.end method

.method private static q(Lnet/time4j/engine/x;)Lnet/time4j/engine/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/x<",
            "*>;)",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/x;->K()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lnet/time4j/engine/s;

    .line 21
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 23
    invoke-static {}, Lnet/time4j/format/a;->f()Lnet/time4j/format/a;

    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v0, v1, v2}, Lnet/time4j/engine/s;->b(Ljava/util/Locale;Lnet/time4j/engine/d;)Ljava/util/Set;

    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v0

    .line 35
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Lnet/time4j/engine/q;

    .line 47
    invoke-interface {v1}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 50
    move-result-object v2

    .line 51
    const-string v3, "ETHIOPIAN_HOUR"

    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_1

    .line 59
    return-object v1

    .line 60
    :cond_2
    const/4 p0, 0x0

    .line 61
    return-object p0
.end method

.method private r(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;CILjava/util/Locale;)Ljava/util/Map;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Lnet/time4j/engine/x<",
            "*>;CI",
            "Ljava/util/Locale;",
            ")",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p1

    .line 3
    move-object/from16 v2, p2

    .line 5
    move/from16 v4, p3

    .line 7
    move/from16 v5, p4

    .line 9
    const/16 v0, 0x67

    .line 11
    if-ne v4, v0, :cond_0

    .line 13
    sget-object v0, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 15
    const/16 v2, 0x12

    .line 17
    sget-object v3, Lnet/time4j/format/expert/b0;->SHOW_WHEN_NEGATIVE:Lnet/time4j/format/expert/b0;

    .line 19
    invoke-virtual {v1, v0, v5, v2, v3}, Lnet/time4j/format/expert/c$d;->x(Lnet/time4j/engine/q;IILnet/time4j/format/expert/b0;)Lnet/time4j/format/expert/c$d;

    .line 22
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 24
    return-object v0

    .line 25
    :cond_0
    const/16 v0, 0x47

    .line 27
    if-ne v4, v0, :cond_1

    .line 29
    invoke-static {}, Lnet/time4j/l0;->Y0()Lnet/time4j/engine/j0;

    .line 32
    move-result-object v0

    .line 33
    if-ne v2, v0, :cond_1

    .line 35
    const/4 v6, 0x0

    .line 36
    move-object/from16 v0, p0

    .line 38
    move-object/from16 v3, p5

    .line 40
    invoke-direct/range {v0 .. v6}, Lnet/time4j/format/expert/a0;->l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;

    .line 43
    move-result-object v1

    .line 44
    return-object v1

    .line 45
    :cond_1
    move-object/from16 v3, p5

    .line 47
    invoke-static {v2, v4, v3}, Lnet/time4j/format/expert/a0;->u(Lnet/time4j/engine/x;CLjava/util/Locale;)Ljava/util/Set;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->e0()Lnet/time4j/engine/x;

    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v6}, Lnet/time4j/engine/x;->D()Ljava/lang/Class;

    .line 58
    move-result-object v6

    .line 59
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 62
    move-result-object v6

    .line 63
    invoke-static {v0, v4, v6}, Lnet/time4j/format/expert/a0;->n(Ljava/util/Set;CLjava/lang/String;)Lnet/time4j/engine/q;

    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0}, Lnet/time4j/engine/q;->getType()Ljava/lang/Class;

    .line 70
    move-result-object v7

    .line 71
    const-class v8, Ljava/lang/Integer;

    .line 73
    invoke-virtual {v8, v7}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 76
    move-result v7

    .line 77
    const-string v8, "\""

    .line 79
    const-string v9, " in \""

    .line 81
    const-string v10, "Implementation error: "

    .line 83
    const/4 v11, 0x0

    .line 84
    if-eqz v7, :cond_3

    .line 86
    instance-of v7, v0, Lec/a;

    .line 88
    if-eqz v7, :cond_2

    .line 90
    move-object v11, v0

    .line 91
    check-cast v11, Lnet/time4j/format/v;

    .line 93
    :cond_2
    move-object v7, v0

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    instance-of v7, v0, Lnet/time4j/format/v;

    .line 97
    if-eqz v7, :cond_22

    .line 99
    move-object v7, v0

    .line 100
    check-cast v7, Lnet/time4j/format/v;

    .line 102
    move-object/from16 v16, v11

    .line 104
    move-object v11, v7

    .line 105
    move-object/from16 v7, v16

    .line 107
    :goto_0
    const/16 v12, 0x4c

    .line 109
    if-eq v4, v12, :cond_20

    .line 111
    const/16 v12, 0x4d

    .line 113
    if-eq v4, v12, :cond_1f

    .line 115
    const/16 v12, 0x55

    .line 117
    const/4 v13, 0x5

    .line 118
    const/4 v14, 0x4

    .line 119
    const/4 v15, 0x3

    .line 120
    if-eq v4, v12, :cond_1a

    .line 122
    const/16 v6, 0x57

    .line 124
    const/4 v8, 0x1

    .line 125
    if-eq v4, v6, :cond_18

    .line 127
    const/16 v6, 0x72

    .line 129
    if-eq v4, v6, :cond_17

    .line 131
    const/16 v6, 0x77

    .line 133
    const/4 v9, 0x0

    .line 134
    if-eq v4, v6, :cond_16

    .line 136
    const/16 v6, 0x79

    .line 138
    const/4 v10, 0x2

    .line 139
    if-eq v4, v6, :cond_13

    .line 141
    packed-switch v4, :pswitch_data_0

    .line 144
    packed-switch v4, :pswitch_data_1

    .line 147
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 149
    const-string v1, "Unsupported pattern symbol: "

    .line 151
    invoke-static {v1, v4}, Landroidx/compose/runtime/tooling/f0;->a(Ljava/lang/String;C)Ljava/lang/String;

    .line 154
    move-result-object v1

    .line 155
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 158
    throw v0

    .line 159
    :pswitch_0
    if-gt v5, v10, :cond_4

    .line 161
    invoke-virtual {v1, v0, v5}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 164
    goto/16 :goto_7

    .line 166
    :cond_4
    const/16 v3, 0x45

    .line 168
    move-object/from16 v0, p0

    .line 170
    move v4, v5

    .line 171
    move-object/from16 v5, p5

    .line 173
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/a0;->r(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;CILjava/util/Locale;)Ljava/util/Map;

    .line 176
    goto/16 :goto_7

    .line 178
    :pswitch_1
    if-nez v7, :cond_6

    .line 180
    if-gt v5, v10, :cond_5

    .line 182
    sget-object v0, Lec/a;->W1:Lnet/time4j/engine/c;

    .line 184
    invoke-virtual {v1, v0, v5}, Lnet/time4j/format/expert/c$d;->t0(Lnet/time4j/engine/c;I)Lnet/time4j/format/expert/c$d;

    .line 187
    invoke-virtual {v1, v11}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 190
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 193
    goto/16 :goto_7

    .line 195
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 197
    const-string v1, "Too many pattern letters for day-of-month: "

    .line 199
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 202
    move-result-object v1

    .line 203
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 206
    throw v0

    .line 207
    :cond_6
    invoke-static {v7, v4, v1, v5, v9}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    .line 210
    goto/16 :goto_7

    .line 212
    :pswitch_2
    if-eq v5, v10, :cond_8

    .line 214
    sget-object v2, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 216
    sget-object v3, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 218
    invoke-virtual {v1, v2, v3}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 221
    if-ne v5, v8, :cond_7

    .line 223
    invoke-virtual {v1, v0, v8}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 226
    goto :goto_1

    .line 227
    :cond_7
    const/16 v3, 0x45

    .line 229
    move-object/from16 v0, p0

    .line 231
    move-object/from16 v2, p2

    .line 233
    move v4, v5

    .line 234
    move-object/from16 v5, p5

    .line 236
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/a0;->r(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;CILjava/util/Locale;)Ljava/util/Map;

    .line 239
    :goto_1
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 242
    goto/16 :goto_7

    .line 244
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 246
    const-string v1, "Invalid pattern count of 2 for symbol \'c\'."

    .line 248
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 251
    throw v0

    .line 252
    :pswitch_3
    if-gt v5, v15, :cond_9

    .line 254
    sget-object v0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 256
    goto :goto_2

    .line 257
    :cond_9
    if-ne v5, v14, :cond_a

    .line 259
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 261
    goto :goto_2

    .line 262
    :cond_a
    if-ne v5, v13, :cond_b

    .line 264
    sget-object v0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 266
    :goto_2
    sget-object v2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 268
    invoke-virtual {v1, v2, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 271
    invoke-virtual {v1, v11}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 274
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 277
    goto/16 :goto_7

    .line 279
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 281
    const-string v1, "Too many pattern letters (G): "

    .line 283
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 286
    move-result-object v1

    .line 287
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 290
    throw v0

    .line 291
    :pswitch_4
    if-ne v5, v8, :cond_c

    .line 293
    invoke-virtual {v1, v7, v5}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 296
    goto/16 :goto_7

    .line 298
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 300
    const-string v1, "Too many pattern letters (F): "

    .line 302
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 305
    move-result-object v1

    .line 306
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 309
    throw v0

    .line 310
    :pswitch_5
    if-gt v5, v15, :cond_d

    .line 312
    sget-object v0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 314
    goto :goto_3

    .line 315
    :cond_d
    if-ne v5, v14, :cond_e

    .line 317
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 319
    goto :goto_3

    .line 320
    :cond_e
    if-ne v5, v13, :cond_f

    .line 322
    sget-object v0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 324
    goto :goto_3

    .line 325
    :cond_f
    const/4 v0, 0x6

    .line 326
    if-ne v5, v0, :cond_10

    .line 328
    sget-object v0, Lnet/time4j/format/x;->SHORT:Lnet/time4j/format/x;

    .line 330
    :goto_3
    sget-object v2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 332
    invoke-virtual {v1, v2, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 335
    invoke-virtual {v1, v11}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 338
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 341
    goto/16 :goto_7

    .line 343
    :cond_10
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 345
    const-string v1, "Too many pattern letters (E): "

    .line 347
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 350
    move-result-object v1

    .line 351
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 354
    throw v0

    .line 355
    :pswitch_6
    if-ge v5, v15, :cond_11

    .line 357
    invoke-virtual {v1, v7, v5, v15}, Lnet/time4j/format/expert/c$d;->p(Lnet/time4j/engine/q;II)Lnet/time4j/format/expert/c$d;

    .line 360
    goto/16 :goto_7

    .line 362
    :cond_11
    if-ne v5, v15, :cond_12

    .line 364
    invoke-virtual {v1, v7, v5}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 367
    goto/16 :goto_7

    .line 369
    :cond_12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 371
    const-string v1, "Too many pattern letters (D): "

    .line 373
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 376
    move-result-object v1

    .line 377
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 380
    throw v0

    .line 381
    :cond_13
    invoke-virtual/range {p5 .. p5}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 384
    move-result-object v0

    .line 385
    const-string v2, "am"

    .line 387
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 390
    move-result v0

    .line 391
    if-eqz v0, :cond_14

    .line 393
    invoke-static/range {p2 .. p2}, Lnet/time4j/format/expert/a0;->s(Lnet/time4j/engine/x;)Ljava/lang/String;

    .line 396
    move-result-object v0

    .line 397
    const-string v2, "ethiopic"

    .line 399
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 402
    move-result v0

    .line 403
    if-eqz v0, :cond_14

    .line 405
    sget-object v0, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 407
    sget-object v2, Lnet/time4j/format/j;->ETHIOPIC:Lnet/time4j/format/j;

    .line 409
    invoke-virtual {v1, v0, v2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 412
    goto :goto_4

    .line 413
    :cond_14
    move v8, v9

    .line 414
    :goto_4
    if-ne v5, v10, :cond_15

    .line 416
    invoke-virtual {v1, v7}, Lnet/time4j/format/expert/c$d;->S(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/c$d;

    .line 419
    goto :goto_5

    .line 420
    :cond_15
    invoke-virtual {v1, v7, v5, v9}, Lnet/time4j/format/expert/c$d;->T(Lnet/time4j/engine/q;IZ)Lnet/time4j/format/expert/c$d;

    .line 423
    :goto_5
    if-eqz v8, :cond_21

    .line 425
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 428
    goto/16 :goto_7

    .line 430
    :cond_16
    invoke-static {v7, v4, v1, v5, v9}, Lnet/time4j/format/expert/a0;->e(Lnet/time4j/engine/q;CLnet/time4j/format/expert/c$d;IZ)V

    .line 433
    goto/16 :goto_7

    .line 435
    :cond_17
    sget-object v0, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 437
    sget-object v2, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 439
    invoke-virtual {v1, v0, v2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 442
    sget-object v0, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 444
    const/16 v2, 0x30

    .line 446
    invoke-virtual {v1, v0, v2}, Lnet/time4j/format/expert/c$d;->s0(Lnet/time4j/engine/c;C)Lnet/time4j/format/expert/c$d;

    .line 449
    invoke-virtual {v1, v7, v5, v8}, Lnet/time4j/format/expert/c$d;->T(Lnet/time4j/engine/q;IZ)Lnet/time4j/format/expert/c$d;

    .line 452
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 455
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 458
    goto :goto_7

    .line 459
    :cond_18
    if-ne v5, v8, :cond_19

    .line 461
    invoke-virtual {v1, v7, v8}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 464
    goto :goto_7

    .line 465
    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 467
    const-string v1, "Too many pattern letters (W): "

    .line 469
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 472
    move-result-object v1

    .line 473
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 476
    throw v0

    .line 477
    :cond_1a
    if-eqz v11, :cond_1e

    .line 479
    if-gt v5, v15, :cond_1b

    .line 481
    sget-object v0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 483
    goto :goto_6

    .line 484
    :cond_1b
    if-ne v5, v14, :cond_1c

    .line 486
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 488
    goto :goto_6

    .line 489
    :cond_1c
    if-ne v5, v13, :cond_1d

    .line 491
    sget-object v0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 493
    :goto_6
    sget-object v2, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 495
    invoke-virtual {v1, v2, v0}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 498
    invoke-virtual {v1, v11}, Lnet/time4j/format/expert/c$d;->M(Lnet/time4j/format/v;)Lnet/time4j/format/expert/c$d;

    .line 501
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 504
    goto :goto_7

    .line 505
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 507
    const-string v1, "Too many pattern letters (U): "

    .line 509
    invoke-static {v1, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 512
    move-result-object v1

    .line 513
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 516
    throw v0

    .line 517
    :cond_1e
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 519
    new-instance v2, Ljava/lang/StringBuilder;

    .line 521
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 524
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 527
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 530
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 533
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 536
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 539
    move-result-object v0

    .line 540
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 543
    throw v1

    .line 544
    :cond_1f
    invoke-static {v1, v5, v11}, Lnet/time4j/format/expert/a0;->d(Lnet/time4j/format/expert/c$d;ILnet/time4j/format/v;)V

    .line 547
    goto :goto_7

    .line 548
    :cond_20
    sget-object v0, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 550
    sget-object v2, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 552
    invoke-virtual {v1, v0, v2}, Lnet/time4j/format/expert/c$d;->u0(Lnet/time4j/engine/c;Ljava/lang/Enum;)Lnet/time4j/format/expert/c$d;

    .line 555
    invoke-static {v1, v5, v11}, Lnet/time4j/format/expert/a0;->d(Lnet/time4j/format/expert/c$d;ILnet/time4j/format/v;)V

    .line 558
    invoke-virtual {v1}, Lnet/time4j/format/expert/c$d;->a0()Lnet/time4j/format/expert/c$d;

    .line 561
    :cond_21
    :goto_7
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 563
    return-object v0

    .line 564
    :cond_22
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 566
    new-instance v2, Ljava/lang/StringBuilder;

    .line 568
    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 571
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 574
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 577
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 580
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 586
    move-result-object v0

    .line 587
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 590
    throw v1

    .line 141
    :pswitch_data_0
    .packed-switch 0x44
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 144
    :pswitch_data_1
    .packed-switch 0x63
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static s(Lnet/time4j/engine/x;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/x<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/x;->D()Ljava/lang/Class;

    .line 4
    move-result-object p0

    .line 5
    const-class v0, Lnet/time4j/format/c;

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lnet/time4j/format/c;

    .line 13
    if-nez p0, :cond_0

    .line 15
    const-string p0, "iso8601"

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-interface {p0}, Lnet/time4j/format/c;->value()Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method private static t(Lnet/time4j/format/expert/c$d;)Lnet/time4j/engine/x;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;)",
            "Lnet/time4j/engine/x<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/expert/c$d;->e0()Lnet/time4j/engine/x;

    .line 4
    move-result-object p0

    .line 5
    :goto_0
    instance-of v0, p0, Lnet/time4j/engine/g;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lnet/time4j/engine/x;->a()Lnet/time4j/engine/x;

    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-object p0
.end method

.method private static u(Lnet/time4j/engine/x;CLjava/util/Locale;)Ljava/util/Set;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/x<",
            "*>;C",
            "Ljava/util/Locale;",
            ")",
            "Ljava/util/Set<",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x63

    .line 3
    const/16 v1, 0x65

    .line 5
    const/16 v2, 0x57

    .line 7
    const/16 v3, 0x77

    .line 9
    if-eq p1, v3, :cond_1

    .line 11
    if-eq p1, v2, :cond_1

    .line 13
    if-eq p1, v1, :cond_1

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Lnet/time4j/engine/x;->N()Ljava/util/Set;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lnet/time4j/engine/x;->K()Ljava/util/List;

    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_8

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lnet/time4j/engine/s;

    .line 43
    invoke-static {}, Lnet/time4j/format/a;->f()Lnet/time4j/format/a;

    .line 46
    move-result-object v5

    .line 47
    invoke-interface {v4, p2, v5}, Lnet/time4j/engine/s;->b(Ljava/util/Locale;Lnet/time4j/engine/d;)Ljava/util/Set;

    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 54
    move-result-object v4

    .line 55
    :cond_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_2

    .line 61
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Lnet/time4j/engine/q;

    .line 67
    if-eq p1, v1, :cond_4

    .line 69
    if-ne p1, v0, :cond_5

    .line 71
    :cond_4
    invoke-interface {v5}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 74
    move-result-object v6

    .line 75
    const-string v7, "LOCAL_DAY_OF_WEEK"

    .line 77
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result v6

    .line 81
    if-nez v6, :cond_7

    .line 83
    :cond_5
    if-ne p1, v3, :cond_6

    .line 85
    invoke-interface {v5}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 88
    move-result-object v6

    .line 89
    const-string v7, "WEEK_OF_YEAR"

    .line 91
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v6

    .line 95
    if-nez v6, :cond_7

    .line 97
    :cond_6
    if-ne p1, v2, :cond_3

    .line 99
    invoke-interface {v5}, Lnet/time4j/engine/q;->name()Ljava/lang/String;

    .line 102
    move-result-object v6

    .line 103
    const-string v7, "WEEK_OF_MONTH"

    .line 105
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_3

    .line 111
    :cond_7
    new-instance p0, Ljava/util/HashSet;

    .line 113
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 116
    invoke-virtual {p0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 119
    return-object p0

    .line 120
    :cond_8
    sget-object p0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 122
    return-object p0
.end method

.method private static v(I)Lnet/time4j/format/x;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-gt p0, v0, :cond_0

    .line 4
    sget-object p0, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 6
    return-object p0

    .line 7
    :cond_0
    const/4 v0, 0x4

    .line 8
    if-ne p0, v0, :cond_1

    .line 10
    sget-object p0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 12
    return-object p0

    .line 13
    :cond_1
    const/4 v0, 0x5

    .line 14
    if-ne p0, v0, :cond_2

    .line 16
    sget-object p0, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 18
    return-object p0

    .line 19
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    const-string v1, "Too many pattern letters: "

    .line 23
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 30
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lnet/time4j/format/expert/a0;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lnet/time4j/format/expert/a0;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lnet/time4j/format/expert/a0;

    .line 9
    return-object p0
.end method

.method public static values()[Lnet/time4j/format/expert/a0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/a0;->$VALUES:[Lnet/time4j/format/expert/a0;

    .line 3
    invoke-virtual {v0}, [Lnet/time4j/format/expert/a0;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lnet/time4j/format/expert/a0;

    .line 9
    return-object v0
.end method

.method private static w(C)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x4c

    .line 3
    if-eq p0, v0, :cond_0

    .line 5
    const/16 v0, 0x4d

    .line 7
    if-eq p0, v0, :cond_0

    .line 9
    const/16 v0, 0x55

    .line 11
    if-eq p0, v0, :cond_0

    .line 13
    const/16 v0, 0x57

    .line 15
    if-eq p0, v0, :cond_0

    .line 17
    const/16 v0, 0x67

    .line 19
    if-eq p0, v0, :cond_0

    .line 21
    const/16 v0, 0x72

    .line 23
    if-eq p0, v0, :cond_0

    .line 25
    const/16 v0, 0x77

    .line 27
    if-eq p0, v0, :cond_0

    .line 29
    const/16 v0, 0x79

    .line 31
    if-eq p0, v0, :cond_0

    .line 33
    packed-switch p0, :pswitch_data_0

    .line 36
    packed-switch p0, :pswitch_data_1

    .line 39
    const/4 p0, 0x0

    .line 40
    return p0

    .line 41
    :cond_0
    :pswitch_0
    const/4 p0, 0x1

    .line 42
    return p0

    .line 33
    :pswitch_data_0
    .packed-switch 0x44
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 36
    :pswitch_data_1
    .packed-switch 0x63
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private static x(Lnet/time4j/engine/x;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/x<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/format/expert/a0;->s(Lnet/time4j/engine/x;)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    const-string v0, "iso8601"

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private z(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CI)Ljava/util/Map;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Lnet/time4j/engine/x<",
            "*>;",
            "Ljava/util/Locale;",
            "CI)",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x42

    .line 3
    if-eq p4, v0, :cond_1

    .line 5
    const/16 v0, 0x4f

    .line 7
    if-eq p4, v0, :cond_1

    .line 9
    const/16 v0, 0x51

    .line 11
    if-eq p4, v0, :cond_1

    .line 13
    const/16 v0, 0x53

    .line 15
    if-eq p4, v0, :cond_4

    .line 17
    const/16 v0, 0x5a

    .line 19
    if-eq p4, v0, :cond_3

    .line 21
    const/16 v0, 0x65

    .line 23
    if-eq p4, v0, :cond_1

    .line 25
    const/16 v0, 0x67

    .line 27
    if-eq p4, v0, :cond_1

    .line 29
    const/16 v0, 0x75

    .line 31
    if-eq p4, v0, :cond_2

    .line 33
    const/16 v0, 0x78

    .line 35
    if-eq p4, v0, :cond_1

    .line 37
    const/16 v0, 0x62

    .line 39
    if-eq p4, v0, :cond_1

    .line 41
    const/16 v0, 0x63

    .line 43
    if-eq p4, v0, :cond_1

    .line 45
    const/16 v0, 0x71

    .line 47
    if-eq p4, v0, :cond_1

    .line 49
    const/16 v0, 0x72

    .line 51
    if-eq p4, v0, :cond_1

    .line 53
    packed-switch p4, :pswitch_data_0

    .line 56
    const/4 v7, 0x1

    .line 57
    move-object v1, p0

    .line 58
    move-object v2, p1

    .line 59
    move-object v3, p2

    .line 60
    move-object v4, p3

    .line 61
    move v5, p4

    .line 62
    move v6, p5

    .line 63
    invoke-direct/range {v1 .. v7}, Lnet/time4j/format/expert/a0;->l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;

    .line 66
    move-result-object p1

    .line 67
    return-object p1

    .line 68
    :pswitch_0
    move-object v1, p1

    .line 69
    move-object v2, p2

    .line 70
    move-object v3, p3

    .line 71
    move v5, p5

    .line 72
    const/4 p1, 0x4

    .line 73
    if-ge v5, p1, :cond_0

    .line 75
    const/16 v4, 0x58

    .line 77
    const/4 v6, 0x1

    .line 78
    move-object v0, p0

    .line 79
    invoke-direct/range {v0 .. v6}, Lnet/time4j/format/expert/a0;->l(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CIZ)Ljava/util/Map;

    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 86
    const-string p2, "Too many pattern letters (X): "

    .line 88
    invoke-static {p2, v5}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 91
    move-result-object p2

    .line 92
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    throw p1

    .line 96
    :pswitch_1
    move-object v1, p1

    .line 97
    move-object v3, p3

    .line 98
    move v5, p5

    .line 99
    invoke-static {v3}, Lnet/time4j/i1;->k(Ljava/util/Locale;)Lnet/time4j/i1;

    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Lnet/time4j/i1;->a()Lnet/time4j/c;

    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v1, p1, v5}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 110
    goto :goto_0

    .line 111
    :cond_1
    :pswitch_2
    move p1, p4

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    move-object v1, p1

    .line 114
    move v5, p5

    .line 115
    sget-object p1, Lnet/time4j/l0;->w:Lnet/time4j/f0;

    .line 117
    invoke-virtual {v1, p1, v5}, Lnet/time4j/format/expert/c$d;->m(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 120
    goto :goto_0

    .line 121
    :cond_3
    move-object v1, p1

    .line 122
    move p1, p4

    .line 123
    const/4 p2, 0x2

    .line 124
    const/4 p3, 0x0

    .line 125
    invoke-static {v1, p1, p2, p3}, Lnet/time4j/format/expert/a0;->f(Lnet/time4j/format/expert/c$d;CIZ)V

    .line 128
    goto :goto_0

    .line 129
    :cond_4
    move-object v1, p1

    .line 130
    move v5, p5

    .line 131
    sget-object p1, Lnet/time4j/m0;->D:Lnet/time4j/q0;

    .line 133
    invoke-virtual {v1, p1, v5}, Lnet/time4j/format/expert/c$d;->l(Lnet/time4j/engine/q;I)Lnet/time4j/format/expert/c$d;

    .line 136
    :goto_0
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 138
    return-object p1

    .line 139
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 141
    const-string p3, "CLDR pattern symbol not supported in SimpleDateFormat-style: "

    .line 143
    invoke-static {p3, p1}, Landroidx/compose/runtime/tooling/f0;->a(Ljava/lang/String;C)Ljava/lang/String;

    .line 146
    move-result-object p1

    .line 147
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    throw p2

    .line 53
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method y(Lnet/time4j/format/expert/c$d;Ljava/util/Locale;CI)Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c$d<",
            "*>;",
            "Ljava/util/Locale;",
            "CI)",
            "Ljava/util/Map<",
            "Lnet/time4j/engine/q<",
            "*>;",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lnet/time4j/format/expert/a0;->t(Lnet/time4j/format/expert/c$d;)Lnet/time4j/engine/x;

    .line 4
    move-result-object v2

    .line 5
    sget-object v0, Lnet/time4j/format/expert/a0$a;->a:[I

    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_6

    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_5

    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_4

    .line 22
    const/4 v1, 0x4

    .line 23
    if-eq v0, v1, :cond_1

    .line 25
    const/4 v1, 0x5

    .line 26
    if-ne v0, v1, :cond_0

    .line 28
    invoke-direct {p0, p1, p3, p4, p2}, Lnet/time4j/format/expert/a0;->m(Lnet/time4j/format/expert/c$d;CILjava/util/Locale;)Ljava/util/Map;

    .line 31
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 33
    return-object p1

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 36
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1

    .line 44
    :cond_1
    invoke-virtual {v2}, Lnet/time4j/engine/x;->D()Ljava/lang/Class;

    .line 47
    move-result-object v0

    .line 48
    const-class v1, Lnet/time4j/engine/n;

    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_2

    .line 56
    const-class v1, Lnet/time4j/engine/m;

    .line 58
    invoke-virtual {v1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_3

    .line 64
    :cond_2
    move-object v0, p0

    .line 65
    move-object v1, p1

    .line 66
    move-object v5, p2

    .line 67
    move v3, p3

    .line 68
    move v4, p4

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 72
    const-string p2, "No calendar chronology."

    .line 74
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 77
    throw p1

    .line 78
    :goto_0
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/a0;->r(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;CILjava/util/Locale;)Ljava/util/Map;

    .line 81
    move-result-object p1

    .line 82
    return-object p1

    .line 83
    :cond_4
    move-object v1, p1

    .line 84
    move-object v3, p2

    .line 85
    move v4, p3

    .line 86
    move v5, p4

    .line 87
    invoke-direct {p0, v1, v3, v4, v5}, Lnet/time4j/format/expert/a0;->k(Lnet/time4j/format/expert/c$d;Ljava/util/Locale;CI)Ljava/util/Map;

    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_5
    move-object v0, p0

    .line 93
    move-object v1, p1

    .line 94
    move-object v3, p2

    .line 95
    move v4, p3

    .line 96
    move v5, p4

    .line 97
    invoke-direct/range {v0 .. v5}, Lnet/time4j/format/expert/a0;->z(Lnet/time4j/format/expert/c$d;Lnet/time4j/engine/x;Ljava/util/Locale;CI)Ljava/util/Map;

    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_6
    move-object v1, p1

    .line 103
    move-object v3, p2

    .line 104
    move v4, p3

    .line 105
    move v5, p4

    .line 106
    invoke-direct {p0, v1, v3, v4, v5}, Lnet/time4j/format/expert/a0;->j(Lnet/time4j/format/expert/c$d;Ljava/util/Locale;CI)Ljava/util/Map;

    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method
