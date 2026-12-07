.class final Lnet/time4j/history/l;
.super Lnet/time4j/history/internal/c;
.source "HistoricIntegerElement.java"

# interfaces
.implements Lec/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/history/l$a;
    }
.end annotation


# static fields
.field static final g:I = 0x2

.field static final h:I = 0x3

.field static final i:I = 0x4

.field static final j:I = 0x5

.field static final k:I = 0x6

.field static final l:I = 0x7

.field static final m:I = 0x8

.field private static final serialVersionUID:J = -0x57320d091e13d96cL


# instance fields
.field private final transient f:I

.field private final history:Lnet/time4j/history/d;


# direct methods
.method constructor <init>(CIILnet/time4j/history/d;I)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p5}, Lnet/time4j/history/l;->b0(I)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p1, p2, p3}, Lnet/time4j/history/internal/c;-><init>(Ljava/lang/String;CII)V

    .line 8
    iput-object p4, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 10
    iput p5, p0, Lnet/time4j/history/l;->f:I

    .line 12
    return-void
.end method

.method private P(Ljava/lang/String;I)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    if-gt v0, p2, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    const-string v2, "Element "

    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    const-string v2, " cannot be printed as the formatted value "

    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    const-string p1, " exceeds the maximum width of "

    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    const-string p1, "."

    .line 39
    invoke-static {v1, p2, p1}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    throw v0
.end method

.method private Q(Lnet/time4j/format/j;CIII)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p1, p3}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x2f

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {p1}, Lnet/time4j/format/j;->l()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    const/16 v1, 0x64

    .line 26
    if-lt p4, v1, :cond_1

    .line 28
    invoke-static {p3, v1}, Lnet/time4j/base/c;->a(II)I

    .line 31
    move-result p3

    .line 32
    invoke-static {p4, v1}, Lnet/time4j/base/c;->a(II)I

    .line 35
    move-result v2

    .line 36
    if-ne p3, v2, :cond_1

    .line 38
    invoke-static {p4, v1}, Lnet/time4j/base/c;->c(II)I

    .line 41
    move-result p3

    .line 42
    const/16 p4, 0xa

    .line 44
    if-ge p3, p4, :cond_0

    .line 46
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    :cond_0
    invoke-virtual {p1, p3}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 52
    move-result-object p3

    .line 53
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {p1, p4}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    :goto_0
    invoke-virtual {p1}, Lnet/time4j/format/j;->l()Z

    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_2

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1, p5, p2}, Lnet/time4j/history/l;->W(Ljava/lang/String;IC)Ljava/lang/String;

    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    move-result-object p1

    .line 83
    return-object p1
.end method

.method private R(III)I
    .locals 2

    .prologue
    .line 1
    if-ltz p2, :cond_1

    .line 3
    const/16 v0, 0x64

    .line 5
    if-ge p2, v0, :cond_1

    .line 7
    if-lt p1, v0, :cond_1

    .line 9
    const/16 v1, 0xa

    .line 11
    if-ge p2, v1, :cond_0

    .line 13
    move v0, v1

    .line 14
    :cond_0
    invoke-static {p1, v0}, Lnet/time4j/base/c;->c(II)I

    .line 17
    move-result v1

    .line 18
    sub-int v1, p2, v1

    .line 20
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 23
    move-result v1

    .line 24
    if-gt v1, p3, :cond_1

    .line 26
    invoke-static {p1, v0}, Lnet/time4j/base/c;->a(II)I

    .line 29
    move-result p1

    .line 30
    mul-int/2addr p1, v0

    .line 31
    add-int/2addr p1, p2

    .line 32
    return p1

    .line 33
    :cond_1
    const p1, 0x7fffffff

    .line 36
    return p1
.end method

.method private V(Lnet/time4j/engine/d;Lnet/time4j/format/m;)Lnet/time4j/format/u;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 5
    invoke-interface {p1, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/Locale;

    .line 11
    invoke-static {v0}, Lnet/time4j/format/b;->f(Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 17
    sget-object v2, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 19
    invoke-interface {p1, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lnet/time4j/format/x;

    .line 25
    invoke-virtual {v0, p1, p2}, Lnet/time4j/format/b;->n(Lnet/time4j/format/x;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method private static W(Ljava/lang/String;IC)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    if-gt p1, v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    sub-int/2addr p1, v0

    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-ge v0, p1, :cond_1

    .line 17
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method private static a0(Lnet/time4j/format/j;CLjava/lang/CharSequence;ILjava/text/ParsePosition;Lnet/time4j/format/g;)I
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/format/j;->l()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide/16 v2, 0x0

    .line 8
    if-eqz v0, :cond_7

    .line 10
    sget-object v0, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 12
    if-ne p0, v0, :cond_0

    .line 14
    invoke-interface {p2, p3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 17
    move-result v0

    .line 18
    const/16 v4, 0x2d

    .line 20
    if-ne v0, v4, :cond_0

    .line 22
    add-int/lit8 v0, p3, 0x1

    .line 24
    const/4 v4, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v0, p3

    .line 27
    move v4, v1

    .line 28
    :goto_0
    invoke-virtual {p5}, Lnet/time4j/format/g;->c()Z

    .line 31
    move-result p5

    .line 32
    if-eqz p5, :cond_1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    invoke-virtual {p0}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 42
    move-result v1

    .line 43
    :goto_1
    add-int/lit8 p0, v0, 0x9

    .line 45
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 48
    move-result p5

    .line 49
    invoke-static {p0, p5}, Ljava/lang/Math;->min(II)I

    .line 52
    move-result p0

    .line 53
    move p5, v0

    .line 54
    :goto_2
    if-ge v0, p0, :cond_3

    .line 56
    invoke-interface {p2, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 59
    move-result v5

    .line 60
    sub-int/2addr v5, p1

    .line 61
    const-wide/16 v6, 0xa

    .line 63
    const/16 v8, 0x9

    .line 65
    if-ltz v5, :cond_2

    .line 67
    if-gt v5, v8, :cond_2

    .line 69
    mul-long/2addr v2, v6

    .line 70
    int-to-long v5, v5

    .line 71
    add-long/2addr v2, v5

    .line 72
    add-int/lit8 p5, p5, 0x1

    .line 74
    goto :goto_3

    .line 75
    :cond_2
    if-eqz v1, :cond_3

    .line 77
    if-eq p1, v1, :cond_3

    .line 79
    invoke-interface {p2, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 82
    move-result p1

    .line 83
    sub-int/2addr p1, v1

    .line 84
    if-ltz p1, :cond_3

    .line 86
    if-gt p1, v8, :cond_3

    .line 88
    mul-long/2addr v2, v6

    .line 89
    int-to-long v5, p1

    .line 90
    add-long/2addr v2, v5

    .line 91
    add-int/lit8 p5, p5, 0x1

    .line 93
    move p1, v1

    .line 94
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    const-wide/32 p0, 0x7fffffff

    .line 100
    cmp-long p0, v2, p0

    .line 102
    if-lez p0, :cond_4

    .line 104
    invoke-virtual {p4, p3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 107
    const/high16 p0, -0x80000000

    .line 109
    return p0

    .line 110
    :cond_4
    if-eqz v4, :cond_6

    .line 112
    add-int/lit8 p0, p3, 0x1

    .line 114
    if-ne p5, p0, :cond_5

    .line 116
    goto :goto_5

    .line 117
    :cond_5
    invoke-static {v2, v3}, Lnet/time4j/base/c;->k(J)J

    .line 120
    move-result-wide p0

    .line 121
    move-wide v2, p0

    .line 122
    :cond_6
    move p3, p5

    .line 123
    goto :goto_5

    .line 124
    :cond_7
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 127
    move-result p1

    .line 128
    move v0, p3

    .line 129
    :goto_4
    if-ge v0, p1, :cond_8

    .line 131
    invoke-interface {p2, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 134
    move-result v4

    .line 135
    invoke-virtual {p0, v4}, Lnet/time4j/format/j;->h(C)Z

    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_8

    .line 141
    add-int/lit8 v1, v1, 0x1

    .line 143
    add-int/lit8 v0, v0, 0x1

    .line 145
    goto :goto_4

    .line 146
    :cond_8
    if-lez v1, :cond_9

    .line 148
    add-int/2addr v1, p3

    .line 149
    invoke-interface {p2, p3, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 152
    move-result-object p1

    .line 153
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p0, p1, p5}, Lnet/time4j/format/j;->o(Ljava/lang/String;Lnet/time4j/format/g;)I

    .line 160
    move-result p0

    .line 161
    int-to-long v2, p0

    .line 162
    move p3, v1

    .line 163
    :cond_9
    :goto_5
    invoke-virtual {p4, p3}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 166
    long-to-int p0, v2

    .line 167
    return p0
.end method

.method private static b0(I)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 6
    const-string v1, "Unknown element index: "

    .line 8
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0

    .line 16
    :pswitch_0
    const-string p0, "CENTURY_OF_ERA"

    .line 18
    return-object p0

    .line 19
    :pswitch_1
    const-string p0, "YEAR_BEFORE"

    .line 21
    return-object p0

    .line 22
    :pswitch_2
    const-string p0, "YEAR_AFTER"

    .line 24
    return-object p0

    .line 25
    :pswitch_3
    const-string p0, "HISTORIC_DAY_OF_YEAR"

    .line 27
    return-object p0

    .line 28
    :pswitch_4
    const-string p0, "HISTORIC_DAY_OF_MONTH"

    .line 30
    return-object p0

    .line 31
    :pswitch_5
    const-string p0, "HISTORIC_MONTH"

    .line 33
    return-object p0

    .line 34
    :pswitch_6
    const-string p0, "YEAR_OF_ERA"

    .line 36
    return-object p0

    .line 1
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "YEAR_OF_ERA"

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 15
    invoke-virtual {v0}, Lnet/time4j/history/d;->M()Lnet/time4j/format/v;

    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const-string v1, "HISTORIC_MONTH"

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 30
    invoke-virtual {v0}, Lnet/time4j/history/d;->C()Lnet/time4j/format/v;

    .line 33
    move-result-object v0

    .line 34
    return-object v0

    .line 35
    :cond_1
    const-string v1, "HISTORIC_DAY_OF_MONTH"

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 45
    invoke-virtual {v0}, Lnet/time4j/history/d;->g()Lnet/time4j/engine/q;

    .line 48
    move-result-object v0

    .line 49
    return-object v0

    .line 50
    :cond_2
    const-string v1, "HISTORIC_DAY_OF_YEAR"

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_3

    .line 58
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 60
    invoke-virtual {v0}, Lnet/time4j/history/d;->h()Lnet/time4j/engine/q;

    .line 63
    move-result-object v0

    .line 64
    return-object v0

    .line 65
    :cond_3
    const-string v1, "YEAR_AFTER"

    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 73
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 75
    sget-object v1, Lnet/time4j/history/p;->AFTER_NEW_YEAR:Lnet/time4j/history/p;

    .line 77
    invoke-virtual {v0, v1}, Lnet/time4j/history/d;->L(Lnet/time4j/history/p;)Lnet/time4j/engine/q;

    .line 80
    move-result-object v0

    .line 81
    return-object v0

    .line 82
    :cond_4
    const-string v1, "YEAR_BEFORE"

    .line 84
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    move-result v1

    .line 88
    if-eqz v1, :cond_5

    .line 90
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 92
    sget-object v1, Lnet/time4j/history/p;->BEFORE_NEW_YEAR:Lnet/time4j/history/p;

    .line 94
    invoke-virtual {v0, v1}, Lnet/time4j/history/d;->L(Lnet/time4j/history/p;)Lnet/time4j/engine/q;

    .line 97
    move-result-object v0

    .line 98
    return-object v0

    .line 99
    :cond_5
    const-string v1, "CENTURY_OF_ERA"

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_6

    .line 107
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 109
    invoke-virtual {v0}, Lnet/time4j/history/d;->b()Lnet/time4j/engine/q;

    .line 112
    move-result-object v0

    .line 113
    return-object v0

    .line 114
    :cond_6
    new-instance v1, Ljava/io/InvalidObjectException;

    .line 116
    const-string v2, "Unknown element: "

    .line 118
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    move-result-object v0

    .line 122
    invoke-direct {v1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 125
    throw v1
.end method


# virtual methods
.method protected A(Lnet/time4j/engine/e;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/e<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 3
    check-cast p1, Lnet/time4j/history/l;

    .line 5
    iget-object p1, p1, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 7
    invoke-virtual {v0, p1}, Lnet/time4j/history/d;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public D0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Lnet/time4j/format/j;CII)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/history/l;->f:I

    .line 3
    const/4 v1, 0x5

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget-object p3, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 8
    invoke-virtual {p3}, Lnet/time4j/history/d;->h()Lnet/time4j/engine/q;

    .line 11
    move-result-object p3

    .line 12
    invoke-interface {p1, p3}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 23
    return-void

    .line 24
    :cond_0
    instance-of v0, p1, Lnet/time4j/base/a;

    .line 26
    if-eqz v0, :cond_1

    .line 28
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 30
    check-cast p1, Lnet/time4j/base/a;

    .line 32
    invoke-static {p1}, Lnet/time4j/l0;->d1(Lnet/time4j/base/a;)Lnet/time4j/l0;

    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v0, p1}, Lnet/time4j/history/d;->e(Lnet/time4j/l0;)Lnet/time4j/history/h;

    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 43
    invoke-virtual {v0}, Lnet/time4j/history/d;->f()Lnet/time4j/engine/q;

    .line 46
    move-result-object v0

    .line 47
    invoke-interface {p1, v0}, Lnet/time4j/engine/p;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lnet/time4j/history/h;

    .line 53
    :goto_0
    iget v0, p0, Lnet/time4j/history/l;->f:I

    .line 55
    const/4 v1, 0x2

    .line 56
    const/4 v2, 0x0

    .line 57
    if-eq v0, v1, :cond_6

    .line 59
    const/4 v1, 0x3

    .line 60
    if-eq v0, v1, :cond_3

    .line 62
    const/4 p3, 0x4

    .line 63
    if-ne v0, p3, :cond_2

    .line 65
    invoke-virtual {p1}, Lnet/time4j/history/h;->b()I

    .line 68
    move-result p1

    .line 69
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 72
    move-result-object p1

    .line 73
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 76
    return-void

    .line 77
    :cond_2
    new-instance p1, Lnet/time4j/engine/ChronoException;

    .line 79
    new-instance p2, Ljava/lang/StringBuilder;

    .line 81
    const-string p3, "Not printable as text: "

    .line 83
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 89
    move-result-object p3

    .line 90
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    move-result-object p2

    .line 97
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 100
    throw p1

    .line 101
    :cond_3
    sget-object v0, Lec/a;->W1:Lnet/time4j/engine/c;

    .line 103
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    move-result-object v1

    .line 107
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Ljava/lang/Integer;

    .line 113
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 116
    move-result v0

    .line 117
    invoke-virtual {p1}, Lnet/time4j/history/h;->d()I

    .line 120
    move-result p1

    .line 121
    if-nez v0, :cond_4

    .line 123
    sget-object p4, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 125
    sget-object p5, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 127
    invoke-interface {p3, p4, p5}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    move-result-object p4

    .line 131
    check-cast p4, Lnet/time4j/format/m;

    .line 133
    invoke-direct {p0, p3, p4}, Lnet/time4j/history/l;->V(Lnet/time4j/engine/d;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 136
    move-result-object p3

    .line 137
    invoke-static {p1}, Lnet/time4j/e0;->n(I)Lnet/time4j/e0;

    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p3, p1}, Lnet/time4j/format/u;->g(Ljava/lang/Enum;)Ljava/lang/String;

    .line 144
    move-result-object p1

    .line 145
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 148
    return-void

    .line 149
    :cond_4
    invoke-virtual {p4, p1}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p4}, Lnet/time4j/format/j;->l()Z

    .line 156
    move-result p3

    .line 157
    if-eqz p3, :cond_5

    .line 159
    invoke-static {p1, v0, p5}, Lnet/time4j/history/l;->W(Ljava/lang/String;IC)Ljava/lang/String;

    .line 162
    move-result-object p1

    .line 163
    :cond_5
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 166
    return-void

    .line 167
    :cond_6
    iget-object v0, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 169
    invoke-virtual {v0}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {p1}, Lnet/time4j/history/h;->e()I

    .line 176
    move-result v7

    .line 177
    sget-object v1, Lnet/time4j/history/o;->d:Lnet/time4j/history/o;

    .line 179
    invoke-virtual {v1, v0}, Lnet/time4j/history/o;->equals(Ljava/lang/Object;)Z

    .line 182
    move-result v1

    .line 183
    const/4 v9, 0x0

    .line 184
    if-nez v1, :cond_8

    .line 186
    invoke-virtual {v0, p1}, Lnet/time4j/history/o;->c(Lnet/time4j/history/h;)I

    .line 189
    move-result v6

    .line 190
    if-eq v6, v7, :cond_8

    .line 192
    sget-object p1, Lnet/time4j/history/d;->p:Lnet/time4j/engine/c;

    .line 194
    sget-object v0, Lnet/time4j/history/p;->DUAL_DATING:Lnet/time4j/history/p;

    .line 196
    invoke-interface {p3, p1, v0}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    move-result-object p1

    .line 200
    if-ne p1, v0, :cond_7

    .line 202
    move-object v3, p0

    .line 203
    move-object v4, p4

    .line 204
    move v5, p5

    .line 205
    move/from16 v8, p6

    .line 207
    invoke-direct/range {v3 .. v8}, Lnet/time4j/history/l;->Q(Lnet/time4j/format/j;CIII)Ljava/lang/String;

    .line 210
    move-result-object v9

    .line 211
    goto :goto_1

    .line 212
    :cond_7
    move v7, v6

    .line 213
    :cond_8
    :goto_1
    if-nez v9, :cond_a

    .line 215
    invoke-virtual {p4}, Lnet/time4j/format/j;->l()Z

    .line 218
    move-result p1

    .line 219
    if-eqz p1, :cond_9

    .line 221
    invoke-virtual {p4, v7}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 224
    move-result-object p1

    .line 225
    move/from16 v8, p6

    .line 227
    invoke-static {p1, v8, p5}, Lnet/time4j/history/l;->W(Ljava/lang/String;IC)Ljava/lang/String;

    .line 230
    move-result-object v9

    .line 231
    goto :goto_2

    .line 232
    :cond_9
    invoke-virtual {p4, v7}, Lnet/time4j/format/j;->q(I)Ljava/lang/String;

    .line 235
    move-result-object v9

    .line 236
    :cond_a
    :goto_2
    invoke-virtual {p4}, Lnet/time4j/format/j;->l()Z

    .line 239
    move-result p1

    .line 240
    if-eqz p1, :cond_e

    .line 242
    invoke-virtual {p4}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 245
    move-result-object p1

    .line 246
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 249
    move-result p1

    .line 250
    if-eq p5, p1, :cond_d

    .line 252
    new-instance p3, Ljava/lang/StringBuilder;

    .line 254
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 260
    move-result v0

    .line 261
    :goto_3
    if-ge v2, v0, :cond_c

    .line 263
    invoke-virtual {v9, v2}, Ljava/lang/String;->charAt(I)C

    .line 266
    move-result v1

    .line 267
    invoke-virtual {p4, v1}, Lnet/time4j/format/j;->h(C)Z

    .line 270
    move-result v6

    .line 271
    if-eqz v6, :cond_b

    .line 273
    sub-int v6, p5, p1

    .line 275
    add-int/2addr v6, v1

    .line 276
    int-to-char v1, v6

    .line 277
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 280
    goto :goto_4

    .line 281
    :cond_b
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 284
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 286
    goto :goto_3

    .line 287
    :cond_c
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    move-result-object v9

    .line 291
    :cond_d
    move/from16 p1, p7

    .line 293
    invoke-direct {p0, v9, p1}, Lnet/time4j/history/l;->P(Ljava/lang/String;I)V

    .line 296
    :cond_e
    invoke-interface {p2, v9}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 299
    return-void
.end method

.method public F(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/engine/r;)Ljava/lang/Integer;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Ljava/text/ParsePosition;",
            "Lnet/time4j/engine/d;",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/history/l;->f:I

    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    if-ne v0, v1, :cond_3

    .line 8
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getIndex()I

    .line 11
    move-result v0

    .line 12
    sget-object v1, Lec/a;->W1:Lnet/time4j/engine/c;

    .line 14
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object v4

    .line 18
    invoke-interface {p3, v1, v4}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/Integer;

    .line 24
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_4

    .line 30
    sget-object p4, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 32
    sget-object v1, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 34
    invoke-interface {p3, p4, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object p4

    .line 38
    check-cast p4, Lnet/time4j/format/m;

    .line 40
    invoke-direct {p0, p3, p4}, Lnet/time4j/history/l;->V(Lnet/time4j/engine/d;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 43
    move-result-object v3

    .line 44
    const-class v4, Lnet/time4j/e0;

    .line 46
    invoke-virtual {v3, p1, p2, v4, p3}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Lnet/time4j/e0;

    .line 52
    if-nez v3, :cond_1

    .line 54
    sget-object v5, Lnet/time4j/format/a;->k:Lnet/time4j/engine/c;

    .line 56
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 58
    invoke-interface {p3, v5, v6}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object v5

    .line 62
    check-cast v5, Ljava/lang/Boolean;

    .line 64
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_1

    .line 70
    const/4 v3, -0x1

    .line 71
    invoke-virtual {p2, v3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 74
    invoke-virtual {p2, v0}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 77
    if-ne p4, v1, :cond_0

    .line 79
    sget-object v1, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 81
    :cond_0
    invoke-direct {p0, p3, v1}, Lnet/time4j/history/l;->V(Lnet/time4j/engine/d;Lnet/time4j/format/m;)Lnet/time4j/format/u;

    .line 84
    move-result-object p4

    .line 85
    invoke-virtual {p4, p1, p2, v4, p3}, Lnet/time4j/format/u;->d(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/lang/Class;Lnet/time4j/engine/d;)Ljava/lang/Enum;

    .line 88
    move-result-object p1

    .line 89
    move-object v3, p1

    .line 90
    check-cast v3, Lnet/time4j/e0;

    .line 92
    :cond_1
    if-nez v3, :cond_2

    .line 94
    return-object v2

    .line 95
    :cond_2
    invoke-virtual {v3}, Lnet/time4j/e0;->h()I

    .line 98
    move-result p1

    .line 99
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :cond_3
    const/4 v1, 0x6

    .line 105
    if-eq v0, v1, :cond_10

    .line 107
    const/4 v1, 0x7

    .line 108
    if-eq v0, v1, :cond_10

    .line 110
    const/16 v1, 0x8

    .line 112
    if-eq v0, v1, :cond_10

    .line 114
    :cond_4
    sget-object v0, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 116
    sget-object v1, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 118
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object v0

    .line 122
    move-object v4, v0

    .line 123
    check-cast v4, Lnet/time4j/format/j;

    .line 125
    sget-object v0, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 127
    invoke-interface {p3, v0}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 130
    move-result v1

    .line 131
    if-eqz v1, :cond_5

    .line 133
    invoke-interface {p3, v0}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Ljava/lang/Character;

    .line 139
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 142
    move-result v0

    .line 143
    :goto_0
    move v5, v0

    .line 144
    goto :goto_1

    .line 145
    :cond_5
    invoke-virtual {v4}, Lnet/time4j/format/j;->l()Z

    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_6

    .line 151
    invoke-virtual {v4}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 154
    move-result-object v0

    .line 155
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 158
    move-result v0

    .line 159
    goto :goto_0

    .line 160
    :cond_6
    const/16 v0, 0x30

    .line 162
    goto :goto_0

    .line 163
    :goto_1
    invoke-virtual {v4}, Lnet/time4j/format/j;->l()Z

    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_7

    .line 169
    sget-object v0, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 171
    :goto_2
    move-object v9, v0

    .line 172
    goto :goto_3

    .line 173
    :cond_7
    sget-object v0, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 175
    sget-object v1, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 177
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Lnet/time4j/format/g;

    .line 183
    goto :goto_2

    .line 184
    :goto_3
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getIndex()I

    .line 187
    move-result v7

    .line 188
    move-object v6, p1

    .line 189
    move-object v8, p2

    .line 190
    invoke-static/range {v4 .. v9}, Lnet/time4j/history/l;->a0(Lnet/time4j/format/j;CLjava/lang/CharSequence;ILjava/text/ParsePosition;Lnet/time4j/format/g;)I

    .line 193
    move-result p1

    .line 194
    move p2, v7

    .line 195
    invoke-virtual {v8}, Ljava/text/ParsePosition;->getIndex()I

    .line 198
    move-result v0

    .line 199
    iget v1, p0, Lnet/time4j/history/l;->f:I

    .line 201
    const/4 v3, 0x2

    .line 202
    if-ne v1, v3, :cond_e

    .line 204
    if-le v0, p2, :cond_e

    .line 206
    sget-object v1, Lnet/time4j/history/o;->d:Lnet/time4j/history/o;

    .line 208
    iget-object v7, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 210
    invoke-virtual {v7}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 213
    move-result-object v7

    .line 214
    invoke-virtual {v1, v7}, Lnet/time4j/history/o;->equals(Ljava/lang/Object;)Z

    .line 217
    move-result v1

    .line 218
    if-nez v1, :cond_e

    .line 220
    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    .line 223
    move-result v1

    .line 224
    if-ge v0, v1, :cond_e

    .line 226
    invoke-interface {v6, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 229
    move-result v1

    .line 230
    const/16 v7, 0x2f

    .line 232
    if-ne v1, v7, :cond_e

    .line 234
    sget-object v1, Lnet/time4j/history/d;->p:Lnet/time4j/engine/c;

    .line 236
    sget-object v7, Lnet/time4j/history/p;->DUAL_DATING:Lnet/time4j/history/p;

    .line 238
    invoke-interface {p3, v1, v7}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    move-result-object p3

    .line 242
    if-ne p3, v7, :cond_e

    .line 244
    add-int/lit8 v7, v0, 0x1

    .line 246
    invoke-static/range {v4 .. v9}, Lnet/time4j/history/l;->a0(Lnet/time4j/format/j;CLjava/lang/CharSequence;ILjava/text/ParsePosition;Lnet/time4j/format/g;)I

    .line 249
    move-result p3

    .line 250
    invoke-virtual {v8}, Ljava/text/ParsePosition;->getIndex()I

    .line 253
    move-result v1

    .line 254
    if-ne v1, v7, :cond_8

    .line 256
    invoke-virtual {v8, v0}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 259
    goto :goto_5

    .line 260
    :cond_8
    iget-object v5, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 262
    invoke-virtual {v5}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 265
    move-result-object v5

    .line 266
    sget-object v6, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 268
    invoke-virtual {v5, v6, p1}, Lnet/time4j/history/o;->f(Lnet/time4j/history/j;I)Lnet/time4j/history/n;

    .line 271
    move-result-object v5

    .line 272
    sget-object v6, Lnet/time4j/history/n;->CALCULUS_PISANUS:Lnet/time4j/history/n;

    .line 274
    if-ne v5, v6, :cond_9

    .line 276
    goto :goto_4

    .line 277
    :cond_9
    const/4 v3, 0x1

    .line 278
    :goto_4
    invoke-direct {p0, p1, p3, v3}, Lnet/time4j/history/l;->R(III)I

    .line 281
    move-result v5

    .line 282
    invoke-virtual {v4}, Lnet/time4j/format/j;->l()Z

    .line 285
    move-result v4

    .line 286
    if-eqz v4, :cond_b

    .line 288
    const v4, 0x7fffffff

    .line 291
    if-eq v5, v4, :cond_b

    .line 293
    if-eqz p4, :cond_a

    .line 295
    sget-object p3, Lnet/time4j/history/internal/c;->e:Lnet/time4j/engine/q;

    .line 297
    invoke-virtual {p4, p3, p1}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 300
    :cond_a
    move v0, v1

    .line 301
    move p1, v5

    .line 302
    goto :goto_5

    .line 303
    :cond_b
    sub-int v4, p3, p1

    .line 305
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 308
    move-result v4

    .line 309
    if-gt v4, v3, :cond_d

    .line 311
    if-eqz p4, :cond_c

    .line 313
    sget-object v0, Lnet/time4j/history/internal/c;->e:Lnet/time4j/engine/q;

    .line 315
    invoke-virtual {p4, v0, p1}, Lnet/time4j/engine/r;->H(Lnet/time4j/engine/q;I)Lnet/time4j/engine/r;

    .line 318
    :cond_c
    move p1, p3

    .line 319
    move v0, v1

    .line 320
    goto :goto_5

    .line 321
    :cond_d
    invoke-virtual {v8, v0}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 324
    :cond_e
    :goto_5
    if-ne v0, p2, :cond_f

    .line 326
    invoke-virtual {v8, p2}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 329
    return-object v2

    .line 330
    :cond_f
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    move-result-object p1

    .line 334
    return-object p1

    .line 335
    :cond_10
    new-instance p1, Lnet/time4j/engine/ChronoException;

    .line 337
    new-instance p2, Ljava/lang/StringBuilder;

    .line 339
    const-string p3, "Not parseable as text element: "

    .line 341
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 344
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 347
    move-result-object p3

    .line 348
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    move-result-object p2

    .line 355
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 358
    throw p1
.end method

.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->l:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Lnet/time4j/format/j;->ARABIC:Lnet/time4j/format/j;

    .line 5
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    move-object v5, v0

    .line 10
    check-cast v5, Lnet/time4j/format/j;

    .line 12
    sget-object v0, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 14
    invoke-interface {p3, v0}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-interface {p3, v0}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Character;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 29
    move-result v0

    .line 30
    :goto_0
    move v6, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-virtual {v5}, Lnet/time4j/format/j;->l()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 38
    invoke-virtual {v5}, Lnet/time4j/format/j;->j()Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    const/4 v1, 0x0

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 46
    move-result v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    const/16 v0, 0x30

    .line 50
    goto :goto_0

    .line 51
    :goto_1
    const/4 v7, 0x1

    .line 52
    const/16 v8, 0xa

    .line 54
    move-object v1, p0

    .line 55
    move-object v2, p1

    .line 56
    move-object v3, p2

    .line 57
    move-object v4, p3

    .line 58
    invoke-virtual/range {v1 .. v8}, Lnet/time4j/history/l;->D0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Lnet/time4j/format/j;CII)V

    .line 61
    return-void
.end method

.method protected K()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Integer;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lnet/time4j/history/l;->F(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/engine/r;)Ljava/lang/Integer;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method protected y(Lnet/time4j/engine/x;)Lnet/time4j/engine/a0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/r<",
            "TT;>;>(",
            "Lnet/time4j/engine/x<",
            "TT;>;)",
            "Lnet/time4j/engine/a0<",
            "TT;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/l0;->p:Lnet/time4j/f;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/engine/x;->R(Lnet/time4j/engine/q;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    new-instance p1, Lnet/time4j/history/l$a;

    .line 11
    iget v0, p0, Lnet/time4j/history/l;->f:I

    .line 13
    iget-object v1, p0, Lnet/time4j/history/l;->history:Lnet/time4j/history/d;

    .line 15
    invoke-direct {p1, v0, v1}, Lnet/time4j/history/l$a;-><init>(ILnet/time4j/history/d;)V

    .line 18
    return-object p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lnet/time4j/history/l;->F(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/engine/r;)Ljava/lang/Integer;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method
